using NUnit.Framework;
using Parking.Domain;

namespace Parking.Domain.Tests;

/// <summary>Week 10: Command, and why a lambda cannot do this job.</summary>
[TestFixture]
public class CommandTests
{
    [Test]
    public void Running_a_command_does_the_thing_and_records_it()
    {
        var barrier = new Barrier();
        var console = new OperatorConsole();

        console.Run(new OpenBarrier(barrier));

        Assert.That(barrier.IsOpen, Is.True);
        Assert.That(console.History, Is.EqualTo(new[] { "Open barrier" }));
    }

    [Test]
    public void Undo_puts_the_world_back()
    {
        var barrier = new Barrier();
        var console = new OperatorConsole();
        console.Run(new OpenBarrier(barrier));

        console.Undo();

        Assert.That(barrier.IsOpen, Is.False);
        Assert.That(console.CanUndo, Is.False);
    }

    [Test]
    public void Undo_restores_the_previous_state_not_an_assumed_one()
    {
        var barrier = new Barrier();
        barrier.Open();                       // already open before we start
        var console = new OperatorConsole();

        console.Run(new OpenBarrier(barrier));
        console.Undo();

        // Naive undo would close it. Correct undo restores what was there.
        Assert.That(barrier.IsOpen, Is.True);
    }

    [Test]
    public void Commands_undo_in_reverse_order()
    {
        var closed = new HashSet<string>();
        var console = new OperatorConsole();

        console.Run(new CloseLevel(closed, "L1"));
        console.Run(new CloseLevel(closed, "L2"));

        console.Undo();

        Assert.That(closed, Is.EquivalentTo(new[] { "L1" }));
    }

    [Test]
    public void Closing_an_already_closed_level_undoes_to_still_closed()
    {
        var closed = new HashSet<string> { "L1" };
        var console = new OperatorConsole();

        console.Run(new CloseLevel(closed, "L1"));
        console.Undo();

        Assert.That(closed, Does.Contain("L1"), "we did not close it, so undo must not open it");
    }

    [Test]
    public void Undoing_nothing_is_an_error_not_a_silent_no_op()
    {
        Assert.Throws<InvalidOperationException>(() => new OperatorConsole().Undo());
    }

    [Test]
    public void The_history_is_an_audit_log_you_get_for_free()
    {
        var barrier = new Barrier();
        var closed = new HashSet<string>();
        var console = new OperatorConsole();

        console.Run(new OpenBarrier(barrier));
        console.Run(new CloseLevel(closed, "L3"));

        Assert.That(console.History, Is.EqualTo(new[] { "Open barrier", "Close level L3" }));
    }
}
