package com.xpinc.soma.stepper.models;

import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\f"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepDescription;", "", "", "text", "", "isSpannable", "<init>", "(Ljava/lang/String;Z)V", "getText", "()Ljava/lang/String;", "component1", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lcom/xpinc/soma/stepper/models/SomaStepDescription;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaStepDescription {
    private final boolean isSpannable;
    public final String text;

    public SomaStepDescription(String str, boolean z) {
        this.text = str;
        this.isSpannable = z;
    }

    public /* synthetic */ SomaStepDescription(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
    }

    public final String getText() {
        if (!this.isSpannable) {
            return this.text;
        }
        String str = this.text;
        return String.valueOf(str != null ? StyleTextExtensionKt.IsEnabledMessage(str, new Style[0]) : null);
    }

    public final String toString() {
        String str = this.text;
        boolean z = this.isSpannable;
        StringBuilder sb = new StringBuilder("SomaStepDescription(text=");
        sb.append(str);
        sb.append(", isSpannable=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final boolean isSpannable() {
        return this.isSpannable;
    }

    public final int hashCode() {
        String str = this.text;
        return ((str == null ? 0 : str.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSpannable);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaStepDescription)) {
            return false;
        }
        SomaStepDescription somaStepDescription = (SomaStepDescription) other;
        return Intrinsics.areEqual(this.text, somaStepDescription.text) && this.isSpannable == somaStepDescription.isSpannable;
    }

    public final SomaStepDescription copy(String text, boolean isSpannable) {
        return new SomaStepDescription(text, isSpannable);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSpannable() {
        return this.isSpannable;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public static /* synthetic */ SomaStepDescription copy$default(SomaStepDescription somaStepDescription, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = somaStepDescription.text;
        }
        if ((i & 2) != 0) {
            z = somaStepDescription.isSpannable;
        }
        return somaStepDescription.copy(str, z);
    }

    public SomaStepDescription() {
        this(null, false, 3, null);
    }
}
