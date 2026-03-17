package org.slf4j.helpers;

import java.io.ObjectStreamException;
import java.io.Serializable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class NamedLoggerBase implements Logger, Serializable {
    protected String IsEnabledMessage;

    NamedLoggerBase() {
    }

    protected Object readResolve() throws ObjectStreamException {
        return LoggerFactory.FlutterError(IsEnabledMessageCompanion());
    }

    @Override // org.slf4j.Logger
    public String IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
