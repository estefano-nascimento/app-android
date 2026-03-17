package com.xpinc.soma.inputs;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionType;", "", "<init>", "()V", "Value", "Unit", "Custom", "Lcom/xpinc/soma/inputs/SomaTransactionType$Custom;", "Lcom/xpinc/soma/inputs/SomaTransactionType$Unit;", "Lcom/xpinc/soma/inputs/SomaTransactionType$Value;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaTransactionType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionType$Value;", "Lcom/xpinc/soma/inputs/SomaTransactionType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Value extends SomaTransactionType {
        public static final Value INSTANCE = new Value();

        private Value() {
            super(null);
        }
    }

    private SomaTransactionType() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionType$Unit;", "Lcom/xpinc/soma/inputs/SomaTransactionType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unit extends SomaTransactionType {
        public static final Unit INSTANCE = new Unit();

        private Unit() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionType$Custom;", "Lcom/xpinc/soma/inputs/SomaTransactionType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Custom extends SomaTransactionType {
        public static final Custom INSTANCE = new Custom();

        private Custom() {
            super(null);
        }
    }

    public /* synthetic */ SomaTransactionType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
