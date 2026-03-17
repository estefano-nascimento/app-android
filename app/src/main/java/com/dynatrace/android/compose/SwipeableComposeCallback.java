package com.dynatrace.android.compose;

import androidx.compose.material.SwipeableState;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.UserActionFactoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lcom/dynatrace/android/compose/SwipeableComposeCallback;", "", "<init>", "()V", "Landroidx/compose/material/SwipeableState;", "state", "", "useSemantics", "", "enterAction", "(Landroidx/compose/material/SwipeableState;Z)V", "", "tag", "Ljava/lang/String;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SwipeableComposeCallback {
    public static final int $stable = 0;
    public static final SwipeableComposeCallback INSTANCE = new SwipeableComposeCallback();
    private static final String tag = Global.LOG_PREFIX + "SwipeableCompose";

    private SwipeableComposeCallback() {
    }

    public final void enterAction(SwipeableState<?> state, boolean useSemantics) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (Global.isAlive.get()) {
            MeasurementProviderImpl measurementProviderImpl = new MeasurementProviderImpl(TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
            UserActionFactoryImpl userActionFactoryImpl = new UserActionFactoryImpl();
            SwipeableInfo swipeableInfo = new SwipeableInfo(state.ToggleMessage(), state.ToggleMessageCompanion(), state);
            if (Global.DEBUG) {
                Utility.zlogD(tag, "onUA: " + swipeableInfo);
            }
            new SwipeActionRecorder(measurementProviderImpl, userActionFactoryImpl, swipeableInfo, SemanticsManager.INSTANCE.fetchNameAndClear(), useSemantics).recordAction();
        }
    }
}
