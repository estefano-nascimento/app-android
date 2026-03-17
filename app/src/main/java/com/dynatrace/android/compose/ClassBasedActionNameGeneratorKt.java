package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import com.dynatrace.android.compose.pager.PagerInfo;
import com.dynatrace.android.compose.pullrefresh.PullRefreshInfo;
import com.dynatrace.android.compose.slider.RangeSliderInfo;
import com.dynatrace.android.compose.slider.SliderInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0001H\u0002¢\u0006\u0004\b\u0002\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u0001*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\f\u001a\u001d\u0010\u0007\u001a\u00020\u0001*\u00020\r2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u000e\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\u0010\u001a\u001d\u0010\u0007\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\u0012\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\u0014\u001a%\u0010\u0007\u001a\u00020\u0001*\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u0007\u0010\u0016\"\u0014\u0010\u0017\u001a\u00020\u00018\u0002X\u0083T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Ljava/lang/Class;", "", "classNameWithoutPackage", "(Ljava/lang/Class;)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/dynatrace/android/compose/ClickableInfo;", "semanticsName", "generateActionName", "(Lcom/dynatrace/android/compose/ClickableInfo;Ljava/lang/String;)Ljava/lang/String;", "Lcom/dynatrace/android/compose/SwipeableInfo;", "", "hideUserData", "(Lcom/dynatrace/android/compose/SwipeableInfo;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/dynatrace/android/compose/ToggleableInfo;", "(Lcom/dynatrace/android/compose/ToggleableInfo;Ljava/lang/String;)Ljava/lang/String;", "Lcom/dynatrace/android/compose/pager/PagerInfo;", "(Lcom/dynatrace/android/compose/pager/PagerInfo;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/dynatrace/android/compose/pullrefresh/PullRefreshInfo;", "(Lcom/dynatrace/android/compose/pullrefresh/PullRefreshInfo;Ljava/lang/String;)Ljava/lang/String;", "Lcom/dynatrace/android/compose/slider/RangeSliderInfo;", "(Lcom/dynatrace/android/compose/slider/RangeSliderInfo;Ljava/lang/String;Z)Ljava/lang/String;", "Lcom/dynatrace/android/compose/slider/SliderInfo;", "(Lcom/dynatrace/android/compose/slider/SliderInfo;Ljava/lang/String;Z)Ljava/lang/String;", "COMPONENT_NAME", "Ljava/lang/String;"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ClassBasedActionNameGeneratorKt {
    private static final String COMPONENT_NAME = "component";

    public static final String generateActionName(ClickableInfo clickableInfo, String str) {
        String strIsEnabledMessage;
        Intrinsics.checkNotNullParameter(clickableInfo, "<this>");
        Role role = clickableInfo.getRole();
        if (role == null || (strIsEnabledMessage = Role.IsEnabledMessage(role.getColorUtilsCompanion())) == null) {
            strIsEnabledMessage = COMPONENT_NAME;
        }
        if (str != null) {
            return "Touch on " + str;
        }
        return "Touch on " + strIsEnabledMessage + " with function " + classNameWithoutPackage(clickableInfo.getFunction().getClass());
    }

    public static final String generateActionName(ToggleableInfo toggleableInfo, String str) {
        String strIsEnabledMessage;
        Intrinsics.checkNotNullParameter(toggleableInfo, "<this>");
        Role role = toggleableInfo.getRole();
        if (role == null || (strIsEnabledMessage = Role.IsEnabledMessage(role.getColorUtilsCompanion())) == null) {
            strIsEnabledMessage = COMPONENT_NAME;
        }
        if (str != null) {
            return "Touch on " + str;
        }
        return "Touch on " + strIsEnabledMessage + " with function " + classNameWithoutPackage(toggleableInfo.getSourceName());
    }

    public static final String generateActionName(SwipeableInfo swipeableInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(swipeableInfo, "<this>");
        if (z) {
            return "Swipe component with " + classNameWithoutPackage(swipeableInfo.getSourceName());
        }
        if (str != null) {
            return "Swipe " + str + " to " + classNameWithoutPackage(swipeableInfo.getSourceName()) + ' ' + swipeableInfo.getToState();
        }
        return "Swipe to " + classNameWithoutPackage(swipeableInfo.getSourceName()) + ' ' + swipeableInfo.getToState();
    }

    public static final String generateActionName(PullRefreshInfo pullRefreshInfo, String str) {
        Intrinsics.checkNotNullParameter(pullRefreshInfo, "<this>");
        if (str != null) {
            return "Swipe to refresh " + str;
        }
        return "Swipe to refresh component with function " + classNameWithoutPackage(pullRefreshInfo.getOnRefresh().getClass());
    }

    public static final String generateActionName(SliderInfo sliderInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(sliderInfo, "<this>");
        if (str != null && !z) {
            return "Slide to select " + str;
        }
        return "Slide component with function " + classNameWithoutPackage(sliderInfo.getSource().getClass());
    }

    public static final String generateActionName(RangeSliderInfo rangeSliderInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(rangeSliderInfo, "<this>");
        if (str != null && !z) {
            return "Slide to select " + str;
        }
        return "Slide component with function " + classNameWithoutPackage(rangeSliderInfo.getSource().getClass());
    }

    public static final String generateActionName(PagerInfo pagerInfo, String str, boolean z) {
        Intrinsics.checkNotNullParameter(pagerInfo, "<this>");
        if (str != null && !z) {
            return "Swipe " + str + " to page index " + pagerInfo.getCurrentPage();
        }
        return "Swipe to page index " + pagerInfo.getCurrentPage();
    }

    private static final String classNameWithoutPackage(String str) {
        return StringsKt.substringAfterLast$default(str, '.', (String) null, 2, (Object) null);
    }

    private static final String classNameWithoutPackage(Class<?> cls) {
        String name = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return classNameWithoutPackage(name);
    }
}
