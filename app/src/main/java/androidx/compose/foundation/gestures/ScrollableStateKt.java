package androidx.compose.foundation.gestures;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0006\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlin/Function1;", "", "p0", "Landroidx/compose/foundation/gestures/ScrollableState;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/gestures/ScrollableState;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/gestures/ScrollableState;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ScrollableStateKt {
    public static final ScrollableState FlutterError(Function1<? super Float, Float> function1) {
        return new DefaultScrollableState(function1);
    }

    public static final ScrollableState IsEnabledMessage(Function1<? super Float, Float> function1, Composer composer) {
        composer.IsEnabledMessage(-180460798);
        final State stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(function1, composer, 0);
        composer.IsEnabledMessage(-492369756);
        DefaultScrollableState defaultScrollableStateICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (defaultScrollableStateICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            defaultScrollableStateICustomTabsCallback_Parcel = new DefaultScrollableState(new Function1<Float, Float>() { // from class: androidx.compose.foundation.gestures.ScrollableStateKt$rememberScrollableState$1$1
                public final Float FlutterError(float f) {
                    return stateIsEnabledMessageCompanion.getIsEnabledMessage().invoke(Float.valueOf(f));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Float invoke(Float f) {
                    return FlutterError(f.floatValue());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }
            });
            composer.FlutterError(defaultScrollableStateICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        ScrollableState scrollableState = (ScrollableState) defaultScrollableStateICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        return scrollableState;
    }
}
