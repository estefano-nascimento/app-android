package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.state.ToggleableState;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.measurement.MeasurementProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.useraction.UserActionFactoryImpl;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B,\u0012\u000e\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000f\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lcom/dynatrace/android/compose/ClickableComposeCallback;", "Lkotlin/Function0;", "", "function", "Landroidx/compose/ui/semantics/Role;", "role", "", "type", "<init>", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/semantics/Role;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "invoke", "()Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/semantics/Role;", "tag", "Ljava/lang/String;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClickableComposeCallback implements Function0<Object> {
    public static final int $stable = 8;
    private final Function0<Object> function;
    private Role role;
    private final String tag;
    private final String type;

    public /* synthetic */ ClickableComposeCallback(Function0 function0, Role role, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, role, str);
    }

    private ClickableComposeCallback(Function0<? extends Object> function, Role role, String type) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(type, "type");
        this.function = function;
        this.role = role;
        this.type = type;
        this.tag = Global.LOG_PREFIX + "ClickableCompose";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!Global.isAlive.get()) {
            return this.function.invoke();
        }
        if (this.role == null) {
            Object objFetchRole = SemanticsManager.INSTANCE.fetchRole();
            this.role = objFetchRole instanceof Role ? (Role) objFetchRole : null;
        }
        MeasurementProviderImpl measurementProviderImpl = new MeasurementProviderImpl(TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        UserActionFactoryImpl userActionFactoryImpl = new UserActionFactoryImpl();
        Function0<Object> function0 = this.function;
        if (function0 instanceof ToggleableDataProvider) {
            ToggleableState state = ((ToggleableDataProvider) function0).getState();
            Intrinsics.checkNotNullExpressionValue(state, "providesToggleableState(...)");
            Role role = this.role;
            String strProvidesSourceName = ((ToggleableDataProvider) this.function).providesSourceName();
            Intrinsics.checkNotNullExpressionValue(strProvidesSourceName, "providesSourceName(...)");
            ToggleableInfo toggleableInfo = new ToggleableInfo(state, role, strProvidesSourceName, null);
            if (Global.DEBUG) {
                Utility.zlogD(this.tag, "onUA: " + toggleableInfo);
            }
            return new ToggleActionRecorder(measurementProviderImpl, userActionFactoryImpl, toggleableInfo, SemanticsManager.INSTANCE.fetchNameAndClear()).recordAction(this.function);
        }
        ClickableInfo clickableInfo = new ClickableInfo(this.type, this.role, function0, null);
        if (Global.DEBUG) {
            Utility.zlogD(this.tag, "onUA: " + clickableInfo);
        }
        return new ClickActionRecorder(measurementProviderImpl, userActionFactoryImpl, clickableInfo, SemanticsManager.INSTANCE.fetchNameAndClear()).recordAction(this.function);
    }
}
