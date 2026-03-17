package com.xpinc.soma.utils;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lcom/xpinc/soma/utils/ViewExtentionKt$asSequence$1$iterator$1;", "", "Landroid/view/View;", "", "hasNext", "()Z", "ColorUtils", "Landroid/view/View;", "FlutterError", "Z", "IsEnabledMessageCompanion", "", "ColorUtilsCompanion", "I", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ViewExtentionKt$asSequence$1$iterator$1 implements Iterator<View>, KMappedMarker {
    private View ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;
    final /* synthetic */ ViewGroup IsEnabledMessageCompanion;

    ViewExtentionKt$asSequence$1$iterator$1(ViewGroup viewGroup) {
        this.IsEnabledMessageCompanion = viewGroup;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.ColorUtils == null && !this.IsEnabledMessageCompanion) {
            View childAt = this.IsEnabledMessageCompanion.getChildAt(this.IsEnabledMessage);
            this.ColorUtils = childAt;
            this.IsEnabledMessage++;
            if (childAt == null) {
                this.IsEnabledMessageCompanion = true;
            }
        }
        return this.ColorUtils != null;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ View next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        View view = this.ColorUtils;
        this.ColorUtils = null;
        Intrinsics.checkNotNull(view);
        return view;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
