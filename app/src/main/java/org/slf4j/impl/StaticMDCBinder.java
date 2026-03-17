package org.slf4j.impl;

import org.slf4j.helpers.NOPMDCAdapter;
import org.slf4j.spi.MDCAdapter;

/* JADX INFO: loaded from: classes11.dex */
public class StaticMDCBinder {
    public static final StaticMDCBinder IsEnabledMessageCompanion = new StaticMDCBinder();

    private StaticMDCBinder() {
    }

    public static MDCAdapter ColorUtils() {
        return new NOPMDCAdapter();
    }

    public static final StaticMDCBinder ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }
}
