package com.dynatrace.android.compose.slider;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0000\u001a\u00020\u00012\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010\t\u001aK\u0010\n\u001a\u00020\b2\u0018\u0010\u0002\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0004\u0012\u00020\u00060\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0011\u001a)\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032\u0006\u0010\u0007\u001a\u00020\u0014H\u0001¢\u0006\u0002\u0010\u0015\u001aE\u0010\u0016\u001a\u00020\u00142\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0001¢\u0006\u0002\u0010\u0017¨\u0006\u0018"}, d2 = {"rememberRangeSliderOnValueChangeCallback", "Lcom/dynatrace/android/compose/slider/RangeSliderValueChangedCallback;", "onValueChange", "Lkotlin/Function1;", "Lkotlin/ranges/ClosedFloatingPointRange;", "", "", "finishedCallback", "Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;", "(Lkotlin/jvm/functions/Function1;Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;Landroidx/compose/runtime/Composer;I)Lcom/dynatrace/android/compose/slider/RangeSliderValueChangedCallback;", "rememberRangeSliderValueFinishedCallback", "modifier", "Landroidx/compose/ui/Modifier;", "onValueChangeFinished", "Lkotlin/Function0;", "useSemantics", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)Lcom/dynatrace/android/compose/slider/RangeSliderValueFinishedCallback;", "rememberSliderOnValueChangeCallback", "Lcom/dynatrace/android/compose/slider/SliderValueChangedCallback;", "Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;", "(Lkotlin/jvm/functions/Function1;Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;Landroidx/compose/runtime/Composer;I)Lcom/dynatrace/android/compose/slider/SliderValueChangedCallback;", "rememberSliderValueFinishedCallback", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLandroidx/compose/runtime/Composer;II)Lcom/dynatrace/android/compose/slider/SliderValueFinishedCallback;", "agent.instrumentorAPI.compose_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class SliderRememberKt {
    public static final SliderValueFinishedCallback rememberSliderValueFinishedCallback(Function1<? super Float, Unit> onValueChange, Modifier modifier, Function0<Unit> function0, boolean z, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composer.IsEnabledMessage(1696842313);
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.ColorUtils(1696842313, i, -1, "com.dynatrace.android.compose.slider.rememberSliderValueFinishedCallback (SliderRemember.kt:31)");
        }
        composer.IsEnabledMessage(1157296644);
        ComposerKt.FlutterError(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(function0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.IsEnabledMessage.FlutterError()) {
            objICustomTabsCallback_Parcel = new SliderValueFinishedCallback(onValueChange, modifier, function0, z);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        SliderValueFinishedCallback sliderValueFinishedCallback = (SliderValueFinishedCallback) objICustomTabsCallback_Parcel;
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.IsEnabledMessage();
        }
        composer.Messages_gKt();
        return sliderValueFinishedCallback;
    }

    public static final SliderValueChangedCallback rememberSliderOnValueChangeCallback(Function1<? super Float, Unit> onValueChange, SliderValueFinishedCallback finishedCallback, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(finishedCallback, "finishedCallback");
        composer.IsEnabledMessage(-352491528);
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.ColorUtils(-352491528, i, -1, "com.dynatrace.android.compose.slider.rememberSliderOnValueChangeCallback (SliderRemember.kt:50)");
        }
        composer.IsEnabledMessage(1157296644);
        ComposerKt.FlutterError(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(onValueChange);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.IsEnabledMessage.FlutterError()) {
            objICustomTabsCallback_Parcel = new SliderValueChangedCallback(onValueChange, finishedCallback);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        SliderValueChangedCallback sliderValueChangedCallback = (SliderValueChangedCallback) objICustomTabsCallback_Parcel;
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.IsEnabledMessage();
        }
        composer.Messages_gKt();
        return sliderValueChangedCallback;
    }

    public static final RangeSliderValueFinishedCallback rememberRangeSliderValueFinishedCallback(Function1<? super ClosedFloatingPointRange<Float>, Unit> onValueChange, Modifier modifier, Function0<Unit> function0, boolean z, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        composer.IsEnabledMessage(201495675);
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.ColorUtils(201495675, i, -1, "com.dynatrace.android.compose.slider.rememberRangeSliderValueFinishedCallback (SliderRemember.kt:75)");
        }
        composer.IsEnabledMessage(1157296644);
        ComposerKt.FlutterError(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(function0);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.IsEnabledMessage.FlutterError()) {
            objICustomTabsCallback_Parcel = new RangeSliderValueFinishedCallback(onValueChange, modifier, function0, z);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        RangeSliderValueFinishedCallback rangeSliderValueFinishedCallback = (RangeSliderValueFinishedCallback) objICustomTabsCallback_Parcel;
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.IsEnabledMessage();
        }
        composer.Messages_gKt();
        return rangeSliderValueFinishedCallback;
    }

    public static final RangeSliderValueChangedCallback rememberRangeSliderOnValueChangeCallback(Function1<? super ClosedFloatingPointRange<Float>, Unit> onValueChange, RangeSliderValueFinishedCallback finishedCallback, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        Intrinsics.checkNotNullParameter(finishedCallback, "finishedCallback");
        composer.IsEnabledMessage(-16661989);
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.ColorUtils(-16661989, i, -1, "com.dynatrace.android.compose.slider.rememberRangeSliderOnValueChangeCallback (SliderRemember.kt:94)");
        }
        composer.IsEnabledMessage(1157296644);
        ComposerKt.FlutterError(composer, "C(remember)P(1):Composables.kt#9igjgp");
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(onValueChange);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.IsEnabledMessage.FlutterError()) {
            objICustomTabsCallback_Parcel = new RangeSliderValueChangedCallback(onValueChange, finishedCallback);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        RangeSliderValueChangedCallback rangeSliderValueChangedCallback = (RangeSliderValueChangedCallback) objICustomTabsCallback_Parcel;
        if (ComposerKt.ColorUtilsCompanion()) {
            ComposerKt.IsEnabledMessage();
        }
        composer.Messages_gKt();
        return rangeSliderValueChangedCallback;
    }
}
