package com.xpinc.soma.buttons.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001(B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000eJD\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b'\u0010\u000e"}, d2 = {"Lcom/xpinc/soma/buttons/model/Action;", "", "", "label", "", "value", "Lcom/xpinc/soma/buttons/model/Action$Operation;", "operation", "", "startSelected", "contentDescription", "<init>", "(Ljava/lang/String;DLcom/xpinc/soma/buttons/model/Action$Operation;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "()Lcom/xpinc/soma/buttons/model/Action$Operation;", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;DLcom/xpinc/soma/buttons/model/Action$Operation;ZLjava/lang/String;)Lcom/xpinc/soma/buttons/model/Action;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "D", "getValue", "Lcom/xpinc/soma/buttons/model/Action$Operation;", "getOperation", "Z", "getStartSelected", "getContentDescription", "Operation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Action {
    private final String contentDescription;
    private final String label;
    private final Operation operation;
    private final boolean startSelected;
    private final double value;

    public Action(String str, double d, Operation operation, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(operation, "");
        this.label = str;
        this.value = d;
        this.operation = operation;
        this.startSelected = z;
        this.contentDescription = str2;
    }

    public /* synthetic */ Action(String str, double d, Operation operation, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, d, operation, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str2);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n"}, d2 = {"Lcom/xpinc/soma/buttons/model/Action$Operation;", "", "<init>", "(Ljava/lang/String;I)V", "PLUS", "MINUS", "DIVIDE", "REPLACE", "REPLACELIMITEDBY", "SELECT", "UNKNOWN"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Operation {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Operation[] $VALUES;
        public static final Operation PLUS = new Operation("PLUS", 0);
        public static final Operation MINUS = new Operation("MINUS", 1);
        public static final Operation DIVIDE = new Operation("DIVIDE", 2);
        public static final Operation REPLACE = new Operation("REPLACE", 3);
        public static final Operation REPLACELIMITEDBY = new Operation("REPLACELIMITEDBY", 4);
        public static final Operation SELECT = new Operation("SELECT", 5);
        public static final Operation UNKNOWN = new Operation("UNKNOWN", 6);

        private Operation(String str, int i) {
        }

        static {
            Operation[] operationArr$values = $values();
            $VALUES = operationArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(operationArr$values);
        }

        public static Operation valueOf(String str) {
            return (Operation) Enum.valueOf(Operation.class, str);
        }

        public static Operation[] values() {
            return (Operation[]) $VALUES.clone();
        }

        public static EnumEntries<Operation> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Operation[] $values() {
            return new Operation[]{PLUS, MINUS, DIVIDE, REPLACE, REPLACELIMITEDBY, SELECT, UNKNOWN};
        }
    }

    public final String toString() {
        String str = this.label;
        double d = this.value;
        Operation operation = this.operation;
        boolean z = this.startSelected;
        String str2 = this.contentDescription;
        StringBuilder sb = new StringBuilder("Action(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(d);
        sb.append(", operation=");
        sb.append(operation);
        sb.append(", startSelected=");
        sb.append(z);
        sb.append(", contentDescription=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.label.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.value);
        int iHashCode2 = this.operation.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.startSelected);
        String str = this.contentDescription;
        return (((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iM2) * 31) + (str == null ? 0 : str.hashCode());
    }

    public final double getValue() {
        return this.value;
    }

    public final boolean getStartSelected() {
        return this.startSelected;
    }

    public final Operation getOperation() {
        return this.operation;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Action)) {
            return false;
        }
        Action action = (Action) other;
        return Intrinsics.areEqual(this.label, action.label) && Double.compare(this.value, action.value) == 0 && this.operation == action.operation && this.startSelected == action.startSelected && Intrinsics.areEqual(this.contentDescription, action.contentDescription);
    }

    public final Action copy(String label, double value, Operation operation, boolean startSelected, String contentDescription) {
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(operation, "");
        return new Action(label, value, operation, startSelected, contentDescription);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getStartSelected() {
        return this.startSelected;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Operation getOperation() {
        return this.operation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public static /* synthetic */ Action copy$default(Action action, String str, double d, Operation operation, boolean z, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = action.label;
        }
        if ((i & 2) != 0) {
            d = action.value;
        }
        double d2 = d;
        if ((i & 4) != 0) {
            operation = action.operation;
        }
        Operation operation2 = operation;
        if ((i & 8) != 0) {
            z = action.startSelected;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str2 = action.contentDescription;
        }
        return action.copy(str, d2, operation2, z2, str2);
    }
}
