package com.dynatrace.android.agent.events.eventsapi.format;

/* JADX INFO: loaded from: classes4.dex */
public class ToStringFormatter<T> implements Formatter<T, String> {
    @Override // com.dynatrace.android.agent.events.eventsapi.format.Formatter
    public String format(T t) {
        if (t == null) {
            return null;
        }
        return String.valueOf(t);
    }
}
