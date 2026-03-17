package org.slf4j.impl;

import org.slf4j.IMarkerFactory;
import org.slf4j.helpers.BasicMarkerFactory;
import org.slf4j.spi.MarkerFactoryBinder;

/* JADX INFO: loaded from: classes11.dex */
public class StaticMarkerBinder implements MarkerFactoryBinder {
    public static final StaticMarkerBinder IsEnabledMessageCompanion = new StaticMarkerBinder();
    public final IMarkerFactory ColorUtilsCompanion = new BasicMarkerFactory();

    private StaticMarkerBinder() {
    }

    public static StaticMarkerBinder IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}
