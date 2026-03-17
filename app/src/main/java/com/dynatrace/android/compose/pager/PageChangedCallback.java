package com.dynatrace.android.compose.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.compose.SemanticsManager;
import com.dynatrace.android.useraction.UserActionFactoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015"}, d2 = {"Lcom/dynatrace/android/compose/pager/PageChangedCallback;", "", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/gestures/Orientation;", "orientation", "", "useSemantics", "<init>", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/gestures/Orientation;Z)V", "", "currentPage", "previousPage", "", "invoke", "(II)V", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/gestures/Orientation;", "", "tag", "Ljava/lang/String;", "Z"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PageChangedCallback {
    private final Modifier modifier;
    private final Orientation orientation;
    private final String tag;
    private final boolean useSemantics;

    public PageChangedCallback(Modifier modifier, Orientation orientation, boolean z) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.modifier = modifier;
        this.orientation = orientation;
        this.useSemantics = z;
        this.tag = Global.LOG_PREFIX + "PageChangedCallback";
    }

    public final void invoke(int currentPage, int previousPage) {
        if (Global.isAlive.get()) {
            MeasurementProviderImpl measurementProviderImpl = new MeasurementProviderImpl(TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
            UserActionFactoryImpl userActionFactoryImpl = new UserActionFactoryImpl();
            PagerInfo pagerInfo = new PagerInfo(currentPage, previousPage, this.orientation);
            if (Global.DEBUG) {
                Utility.zlogD(this.tag, "onUA: " + pagerInfo);
            }
            new PagerActionRecorder(measurementProviderImpl, userActionFactoryImpl, pagerInfo, SemanticsManager.INSTANCE.fetchSemanticsNameFromModifier(this.modifier), this.useSemantics).recordAction();
        }
    }
}
