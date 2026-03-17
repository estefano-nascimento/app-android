package io.jsonwebtoken.impl;

import io.jsonwebtoken.Clock;
import java.util.Date;

/* JADX INFO: loaded from: classes10.dex */
public class FixedClock implements Clock {
    private final Date IsEnabledMessageCompanion;

    public FixedClock() {
        this(new Date());
    }

    private FixedClock(Date date) {
        this.IsEnabledMessageCompanion = date;
    }
}
