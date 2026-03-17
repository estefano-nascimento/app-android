package androidx.compose.ui.platform;

import androidx.compose.ui.node.OwnerScope;
import androidx.compose.ui.semantics.ScrollAxisRange;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u000e\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012"}, d2 = {"Landroidx/compose/ui/platform/ScrollObservationScope;", "Landroidx/compose/ui/node/OwnerScope;", "", "p0", "", "p1", "", "p2", "p3", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "p4", "p5", "<init>", "(ILjava/util/List;)V", "ColorUtils", "Ljava/util/List;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "IsEnabledMessage", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()Z", "ColorUtilsCompanion", "Ljava/lang/Float;", "Messages_gKt", "I", "()I", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class ScrollObservationScope implements OwnerScope {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<ScrollObservationScope> IsEnabledMessageCompanion;
    private final int Messages_gKt;
    Float ColorUtilsCompanion = null;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Float FlutterError = null;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    ScrollAxisRange IsEnabledMessage = null;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    ScrollAxisRange WakelockPlusApiCompanion = null;

    public ScrollObservationScope(int i, List<ScrollObservationScope> list) {
        this.Messages_gKt = i;
        this.IsEnabledMessageCompanion = list;
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessageCompanion.contains(this);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }
}
