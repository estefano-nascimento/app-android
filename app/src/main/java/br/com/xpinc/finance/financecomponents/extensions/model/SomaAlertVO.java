package br.com.xpinc.finance.financecomponents.extensions.model;

import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0013\u0014B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0082\u0001\u0002\u0015\u0016"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "gravity", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "mode", "", "duration", "<init>", "(Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;J)V", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "getGravity", "()Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "getMode", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "J", "getDuration", "()J", "SomaAlertResVO", "SomaAlertTextVO", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertTextVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaAlertVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final long duration;
    private final SomaAlert.Gravity.Type gravity;
    private final SomaAlert.Mode.Type mode;

    private SomaAlertVO(SomaAlert.Gravity.Type type, SomaAlert.Mode.Type type2, long j) {
        this.gravity = type;
        this.mode = type2;
        this.duration = j;
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "", "messageRes", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "gravity", "", "duration", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "mode", "<init>", "(ILcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;JLcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "component1", "()I", "component2", "()Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "component3", "()J", "component4", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "copy", "(ILcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;JLcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertResVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getMessageRes", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "getGravity", "J", "getDuration", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "getMode"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SomaAlertResVO extends SomaAlertVO {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final long duration;
        private final SomaAlert.Gravity.Type gravity;
        private final int messageRes;
        private final SomaAlert.Mode.Type mode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SomaAlertResVO(int i, SomaAlert.Gravity.Type type, long j, SomaAlert.Mode.Type type2) {
            super(type, type2, j, null);
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(type2, "");
            this.messageRes = i;
            this.gravity = type;
            this.duration = j;
            this.mode = type2;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.messageRes;
            SomaAlert.Gravity.Type type = this.gravity;
            long j = this.duration;
            SomaAlert.Mode.Type type2 = this.mode;
            StringBuilder sb = new StringBuilder("SomaAlertResVO(messageRes=");
            sb.append(i2);
            sb.append(", gravity=");
            sb.append(type);
            sb.append(", duration=");
            sb.append(j);
            sb.append(", mode=");
            sb.append(type2);
            sb.append(")");
            String string = sb.toString();
            int i3 = FlutterError + 19;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.messageRes;
            return i3 != 0 ? ((((i4 >>> 122) % this.gravity.hashCode()) >> 64) / UByte$$ExternalSyntheticBackport0.m(this.duration)) * 67 * this.mode.hashCode() : (((((i4 * 31) + this.gravity.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.duration)) * 31) + this.mode.hashCode();
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final SomaAlert.Mode.Type getMode() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 15;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            SomaAlert.Mode.Type type = this.mode;
            int i5 = i2 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return type;
        }

        public final int getMessageRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 69;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.messageRes;
            int i5 = i2 + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final SomaAlert.Gravity.Type getGravity() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            SomaAlert.Gravity.Type type = this.gravity;
            int i5 = i3 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return type;
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final long getDuration() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            long j = this.duration;
            int i5 = i2 + 15;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 97 / 0;
            }
            return j;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 1;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof SomaAlertResVO)) {
                int i5 = i4 + 37;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 61 / 0;
                }
                return false;
            }
            SomaAlertResVO somaAlertResVO = (SomaAlertResVO) other;
            if (this.messageRes != somaAlertResVO.messageRes || this.gravity != somaAlertResVO.gravity) {
                return false;
            }
            if (this.duration != somaAlertResVO.duration) {
                int i7 = i4 + 11;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (this.mode == somaAlertResVO.mode) {
                return true;
            }
            int i9 = i2 + 81;
            int i10 = i9 % 128;
            IsEnabledMessageCompanion = i10;
            int i11 = i9 % 2;
            int i12 = i10 + 117;
            FlutterError = i12 % 128;
            if (i12 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public final SomaAlertResVO copy(int messageRes, SomaAlert.Gravity.Type gravity, long duration, SomaAlert.Mode.Type mode) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(gravity, "");
            Intrinsics.checkNotNullParameter(mode, "");
            SomaAlertResVO somaAlertResVO = new SomaAlertResVO(messageRes, gravity, duration, mode);
            int i2 = FlutterError + 95;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return somaAlertResVO;
        }

        public final SomaAlert.Mode.Type component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            SomaAlert.Mode.Type type = this.mode;
            int i4 = i2 + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 45 / 0;
            }
            return type;
        }

        public final long component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 31;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            long j = this.duration;
            int i5 = i3 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return j;
        }

        public final SomaAlert.Gravity.Type component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            SomaAlert.Gravity.Type type = this.gravity;
            int i4 = i2 + 15;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return type;
            }
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.messageRes;
            int i6 = i2 + 43;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 36 / 0;
            }
            return i5;
        }

        public static /* synthetic */ SomaAlertResVO copy$default(SomaAlertResVO somaAlertResVO, int i, SomaAlert.Gravity.Type type, long j, SomaAlert.Mode.Type type2, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                i = somaAlertResVO.messageRes;
            }
            int i4 = i;
            if ((i2 & 2) != 0) {
                int i5 = FlutterError + 73;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                type = somaAlertResVO.gravity;
            }
            SomaAlert.Gravity.Type type3 = type;
            if ((i2 & 4) != 0) {
                j = somaAlertResVO.duration;
                int i7 = IsEnabledMessageCompanion + 11;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
            }
            long j2 = j;
            if ((i2 & 8) != 0) {
                int i9 = FlutterError + 61;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    SomaAlert.Mode.Type type4 = somaAlertResVO.mode;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                type2 = somaAlertResVO.mode;
            }
            return somaAlertResVO.copy(i4, type3, j2, type2);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertTextVO;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;", "", "message", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "gravity", "", "duration", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "mode", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;JLcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "component3", "()J", "component4", "()Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "copy", "(Ljava/lang/String;Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;JLcom/xpinc/soma/alerts/SomaAlert$Mode$Type;)Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO$SomaAlertTextVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage", "Lcom/xpinc/soma/alerts/SomaAlert$Gravity$Type;", "getGravity", "J", "getDuration", "Lcom/xpinc/soma/alerts/SomaAlert$Mode$Type;", "getMode"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class SomaAlertTextVO extends SomaAlertVO {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final long duration;
        private final SomaAlert.Gravity.Type gravity;
        private final String message;
        private final SomaAlert.Mode.Type mode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SomaAlertTextVO(String str, SomaAlert.Gravity.Type type, long j, SomaAlert.Mode.Type type2) {
            super(type, type2, j, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(type2, "");
            this.message = str;
            this.gravity = type;
            this.duration = j;
            this.mode = type2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.message;
            SomaAlert.Gravity.Type type = this.gravity;
            long j = this.duration;
            SomaAlert.Mode.Type type2 = this.mode;
            StringBuilder sb = new StringBuilder("SomaAlertTextVO(message=");
            sb.append(str);
            sb.append(", gravity=");
            sb.append(type);
            sb.append(", duration=");
            sb.append(j);
            sb.append(", mode=");
            sb.append(type2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.message.hashCode() * 31) + this.gravity.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.duration)) * 31) + this.mode.hashCode();
            int i4 = IsEnabledMessage + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final SomaAlert.Mode.Type getMode() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.mode;
            }
            throw null;
        }

        public final String getMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.message;
            int i5 = i3 + 19;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 86 / 0;
            }
            return str;
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final SomaAlert.Gravity.Type getGravity() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SomaAlert.Gravity.Type type = this.gravity;
            if (i3 != 0) {
                int i4 = 86 / 0;
            }
            return type;
        }

        @Override // br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO
        public final long getDuration() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            long j = this.duration;
            int i5 = i2 + 123;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return j;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 89;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 103;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof SomaAlertTextVO)) {
                return false;
            }
            SomaAlertTextVO somaAlertTextVO = (SomaAlertTextVO) other;
            if (!Intrinsics.areEqual(this.message, somaAlertTextVO.message)) {
                return false;
            }
            if (this.gravity != somaAlertTextVO.gravity) {
                int i7 = FlutterError + 63;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (this.duration != somaAlertTextVO.duration) {
                int i9 = FlutterError + 95;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (this.mode == somaAlertTextVO.mode) {
                return true;
            }
            int i11 = FlutterError + 53;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }

        public final SomaAlertTextVO copy(String message, SomaAlert.Gravity.Type gravity, long duration, SomaAlert.Mode.Type mode) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(message, "");
            Intrinsics.checkNotNullParameter(gravity, "");
            Intrinsics.checkNotNullParameter(mode, "");
            SomaAlertTextVO somaAlertTextVO = new SomaAlertTextVO(message, gravity, duration, mode);
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return somaAlertTextVO;
        }

        public final SomaAlert.Mode.Type component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            SomaAlert.Mode.Type type = this.mode;
            int i5 = i3 + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return type;
        }

        public final long component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.duration;
            }
            int i3 = 19 / 0;
            return this.duration;
        }

        public final SomaAlert.Gravity.Type component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 73;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            SomaAlert.Gravity.Type type = this.gravity;
            int i5 = i3 + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return type;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.message;
            int i5 = i2 + 3;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ SomaAlertTextVO copy$default(SomaAlertTextVO somaAlertTextVO, String str, SomaAlert.Gravity.Type type, long j, SomaAlert.Mode.Type type2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 81;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                str = somaAlertTextVO.message;
            }
            String str2 = str;
            if ((i & 2) != 0) {
                int i5 = FlutterError + 93;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                type = somaAlertTextVO.gravity;
            }
            SomaAlert.Gravity.Type type3 = type;
            if ((i & 4) != 0) {
                j = somaAlertTextVO.duration;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                type2 = somaAlertTextVO.mode;
            }
            return somaAlertTextVO.copy(str2, type3, j2, type2);
        }
    }

    public SomaAlert.Mode.Type getMode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.mode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public SomaAlert.Gravity.Type getGravity() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaAlert.Gravity.Type type = this.gravity;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public long getDuration() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.duration;
        int i4 = i2 + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public /* synthetic */ SomaAlertVO(SomaAlert.Gravity.Type type, SomaAlert.Mode.Type type2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, type2, j);
    }
}
