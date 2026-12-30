package glear.light.client.events.api;

import glear.light.client.utils.eventbus.ICancellable;

public class Event implements ICancellable {
    boolean cancelled = false;

    public void cancel() {
        cancelled = true;
    }

    public void uncancel() {
        cancelled = false;
    }

    public boolean getCancelled() { return this.cancelled; }
    public boolean isCancelled() { return this.cancelled; }
    public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
}
