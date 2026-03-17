package com.dynatrace.android.compose;

import androidx.compose.ui.semantics.Role;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B,\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0007¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u000bR\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lcom/dynatrace/android/compose/ClickableInfo;", "", "", "interactionType", "Landroidx/compose/ui/semantics/Role;", "role", "Lkotlin/Function0;", "function", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/semantics/Role;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "toString", "()Ljava/lang/String;", "Lkotlin/jvm/functions/Function0;", "getFunction", "()Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "getInteractionType", "Landroidx/compose/ui/semantics/Role;", "getRole-RLKlGQI", "()Landroidx/compose/ui/semantics/Role;"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ClickableInfo {
    private final Function0<Object> function;
    private final String interactionType;
    private final Role role;

    public /* synthetic */ ClickableInfo(String str, Role role, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, role, function0);
    }

    public final Function0<Object> getFunction() {
        return this.function;
    }

    public final String getInteractionType() {
        return this.interactionType;
    }

    /* JADX INFO: renamed from: getRole-RLKlGQI, reason: not valid java name and from getter */
    public final Role getRole() {
        return this.role;
    }

    private ClickableInfo(String interactionType, Role role, Function0<? extends Object> function) {
        Intrinsics.checkNotNullParameter(interactionType, "interactionType");
        Intrinsics.checkNotNullParameter(function, "function");
        this.interactionType = interactionType;
        this.role = role;
        this.function = function;
    }

    public final String toString() {
        return "ClickableInfo{interactionType='" + this.interactionType + "', role=" + this.role + ", function=" + this.function.getClass().getName() + '}';
    }
}
