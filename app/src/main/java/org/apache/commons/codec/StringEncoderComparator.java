package org.apache.commons.codec;

import java.util.Comparator;

/* JADX INFO: loaded from: classes11.dex */
public class StringEncoderComparator implements Comparator {
    private final StringEncoder IsEnabledMessage = null;

    @Deprecated
    public StringEncoderComparator() {
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        try {
            return ((Comparable) this.IsEnabledMessage.IsEnabledMessageCompanion(obj)).compareTo((Comparable) this.IsEnabledMessage.IsEnabledMessageCompanion(obj2));
        } catch (EncoderException unused) {
            return 0;
        }
    }
}
