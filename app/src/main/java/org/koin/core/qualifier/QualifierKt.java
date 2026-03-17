package org.koin.core.qualifier;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0004*\n\u0010\u0006\"\u00020\u00002\u00020\u0000"}, d2 = {"", "p0", "Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lorg/koin/core/qualifier/StringQualifier;", "IsEnabledMessage", "QualifierValue"}, k = 2, mv = {2, 2, 0})
public final class QualifierKt {
    public static final StringQualifier IsEnabledMessage(String str) {
        return new StringQualifier(str);
    }

    public static final StringQualifier IsEnabledMessageCompanion(String str) {
        return new StringQualifier(str);
    }
}
