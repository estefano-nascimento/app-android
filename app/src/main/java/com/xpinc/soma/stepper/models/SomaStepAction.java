package com.xpinc.soma.stepper.models;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0001\u0002\t\n"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepAction;", "", "<init>", "()V", "", "isNone", "()Z", "NoneAction", "LinkTextAction", "Lcom/xpinc/soma/stepper/models/SomaStepAction$LinkTextAction;", "Lcom/xpinc/soma/stepper/models/SomaStepAction$NoneAction;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaStepAction {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepAction$NoneAction;", "Lcom/xpinc/soma/stepper/models/SomaStepAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NoneAction extends SomaStepAction {
        public static final NoneAction INSTANCE = new NoneAction();

        private NoneAction() {
            super(null);
        }
    }

    private SomaStepAction() {
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B>\u0012\u001d\b\u0002\u0010\u0006\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\r\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\u0013\u001a\u00020\u00002\u001d\b\u0002\u0010\u0006\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010R,\u0010\u0006\u001a\u0017\u0012\u000b\u0012\t\u0018\u00010\u0003¢\u0006\u0002\b\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepAction$LinkTextAction;", "Lcom/xpinc/soma/stepper/models/SomaStepAction;", "Lkotlin/Function1;", "Lcom/xpinc/soma/stepper/models/SomaStepVO;", "Lkotlin/ParameterName;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "text", "", "icon", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Lkotlin/jvm/functions/Function1;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "copy", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/Integer;)Lcom/xpinc/soma/stepper/models/SomaStepAction$LinkTextAction;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Lkotlin/jvm/functions/Function1;", "getListener", "Ljava/lang/String;", "getText", "Ljava/lang/Integer;", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LinkTextAction extends SomaStepAction {
        private final Integer icon;
        private final Function1<SomaStepVO, Unit> listener;
        private final String text;

        public /* synthetic */ LinkTextAction(Function1 function1, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : num);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public LinkTextAction(Function1<? super SomaStepVO, Unit> function1, String str, Integer num) {
            super(null);
            this.listener = function1;
            this.text = str;
            this.icon = num;
        }

        public final String toString() {
            Function1<SomaStepVO, Unit> function1 = this.listener;
            String str = this.text;
            Integer num = this.icon;
            StringBuilder sb = new StringBuilder("LinkTextAction(listener=");
            sb.append(function1);
            sb.append(", text=");
            sb.append(str);
            sb.append(", icon=");
            sb.append(num);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            Function1<SomaStepVO, Unit> function1 = this.listener;
            int iHashCode = function1 == null ? 0 : function1.hashCode();
            String str = this.text;
            int iHashCode2 = str == null ? 0 : str.hashCode();
            Integer num = this.icon;
            return (((iHashCode * 31) + iHashCode2) * 31) + (num != null ? num.hashCode() : 0);
        }

        public final String getText() {
            return this.text;
        }

        public final Function1<SomaStepVO, Unit> getListener() {
            return this.listener;
        }

        public final Integer getIcon() {
            return this.icon;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkTextAction)) {
                return false;
            }
            LinkTextAction linkTextAction = (LinkTextAction) other;
            return Intrinsics.areEqual(this.listener, linkTextAction.listener) && Intrinsics.areEqual(this.text, linkTextAction.text) && Intrinsics.areEqual(this.icon, linkTextAction.icon);
        }

        public final LinkTextAction copy(Function1<? super SomaStepVO, Unit> listener, String text, Integer icon) {
            return new LinkTextAction(listener, text, icon);
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public final Function1<SomaStepVO, Unit> component1() {
            return this.listener;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LinkTextAction copy$default(LinkTextAction linkTextAction, Function1 function1, String str, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                function1 = linkTextAction.listener;
            }
            if ((i & 2) != 0) {
                str = linkTextAction.text;
            }
            if ((i & 4) != 0) {
                num = linkTextAction.icon;
            }
            return linkTextAction.copy(function1, str, num);
        }

        public LinkTextAction() {
            this(null, null, null, 7, null);
        }
    }

    public final boolean isNone() {
        return Intrinsics.areEqual(this, NoneAction.INSTANCE);
    }

    public /* synthetic */ SomaStepAction(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
