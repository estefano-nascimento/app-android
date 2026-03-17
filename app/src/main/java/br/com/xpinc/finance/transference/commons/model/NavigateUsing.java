package br.com.xpinc.finance.transference.commons.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "", "<init>", "()V", "DeepLink", "Intent", "FlutterIntent", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$DeepLink;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$FlutterIntent;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NavigateUsing {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$DeepLink;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$DeepLink;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DeepLink extends NavigateUsing {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeepLink(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.value;
            StringBuilder sb = new StringBuilder("DeepLink(value=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.value.hashCode();
                throw null;
            }
            int iHashCode = this.value.hashCode();
            int i3 = IsEnabledMessageCompanion + 9;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.value;
            int i4 = i2 + 87;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r5 instanceof br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r4.value, ((br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink) r5).value) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
        
            r5 = br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.IsEnabledMessageCompanion + 61;
            br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.ColorUtils = r5 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
        
            if ((r5 % 2) == 0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
        
            r5 = null;
            r5.hashCode();
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.IsEnabledMessageCompanion
                int r1 = r1 + 83
                int r2 = r1 % 128
                br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L16
                r1 = 31
                int r1 = r1 / r3
                if (r4 != r5) goto L19
                goto L18
            L16:
                if (r4 != r5) goto L19
            L18:
                return r2
            L19:
                boolean r1 = r5 instanceof br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink
                if (r1 != 0) goto L1e
                return r3
            L1e:
                br.com.xpinc.finance.transference.commons.model.NavigateUsing$DeepLink r5 = (br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink) r5
                java.lang.String r1 = r4.value
                java.lang.String r5 = r5.value
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                if (r5 != 0) goto L3b
                int r5 = br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.IsEnabledMessageCompanion
                int r5 = r5 + 61
                int r1 = r5 % 128
                br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.ColorUtils = r1
                int r5 = r5 % r0
                if (r5 == 0) goto L36
                return r3
            L36:
                r5 = 0
                r5.hashCode()
                throw r5
            L3b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.model.NavigateUsing.DeepLink.equals(java.lang.Object):boolean");
        }

        public final DeepLink copy(String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(value, "");
            DeepLink deepLink = new DeepLink(value);
            int i2 = ColorUtils + 47;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return deepLink;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 63;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ DeepLink copy$default(DeepLink deepLink, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 19;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i & 1;
            if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
                str = deepLink.value;
                int i6 = i4 + 93;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return deepLink.copy(str);
        }
    }

    private NavigateUsing() {
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$Intent;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;", "to", "<init>", "(Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;)V", "component1", "()Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;", "copy", "(Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;)Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$Intent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/transference/commons/model/IntentOptions;", "getTo"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Intent extends NavigateUsing {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final IntentOptions to;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Intent(IntentOptions intentOptions) {
            super(null);
            Intrinsics.checkNotNullParameter(intentOptions, "");
            this.to = intentOptions;
        }

        public final String toString() {
            int i = 2 % 2;
            IntentOptions intentOptions = this.to;
            StringBuilder sb = new StringBuilder("Intent(to=");
            sb.append(intentOptions);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 111;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.to.hashCode();
                int i3 = 89 / 0;
            } else {
                iHashCode = this.to.hashCode();
            }
            int i4 = FlutterError + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final IntentOptions getTo() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            IntentOptions intentOptions = this.to;
            if (i3 == 0) {
                int i4 = 6 / 0;
            }
            return intentOptions;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0024, code lost:
        
            if (r5.to == ((br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent) r6).to) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r1 = r1 + 39;
            br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent.IsEnabledMessage = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
        
            if ((r1 % 2) == 0) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent.FlutterError
                int r2 = r1 + 51
                int r3 = r2 % 128
                br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent.IsEnabledMessage = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 != 0) goto L16
                r2 = 16
                int r2 = r2 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r2 = r6 instanceof br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent
                if (r2 != 0) goto L1e
                return r4
            L1e:
                br.com.xpinc.finance.transference.commons.model.NavigateUsing$Intent r6 = (br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent) r6
                br.com.xpinc.finance.transference.commons.model.IntentOptions r2 = r5.to
                br.com.xpinc.finance.transference.commons.model.IntentOptions r6 = r6.to
                if (r2 == r6) goto L27
                return r4
            L27:
                int r1 = r1 + 39
                int r6 = r1 % 128
                br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent.IsEnabledMessage = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L31
                return r3
            L31:
                r6 = 0
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.commons.model.NavigateUsing.Intent.equals(java.lang.Object):boolean");
        }

        public final Intent copy(IntentOptions to) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(to, "");
            Intent intent = new Intent(to);
            int i2 = FlutterError + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public final IntentOptions component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.to;
            }
            throw null;
        }

        public static /* synthetic */ Intent copy$default(Intent intent, IntentOptions intentOptions, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 105;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 != 0) {
                    intentOptions = intent.to;
                    int i5 = 69 / 0;
                } else {
                    intentOptions = intent.to;
                }
                int i6 = i4 + 89;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            return intent.copy(intentOptions);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$FlutterIntent;", "Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/transference/commons/model/NavigateUsing$FlutterIntent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FlutterIntent extends NavigateUsing {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FlutterIntent(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.value;
            StringBuilder sb = new StringBuilder("FlutterIntent(value=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.value.hashCode();
            int i4 = IsEnabledMessageCompanion + 31;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.value;
            if (i3 == 0) {
                int i4 = 60 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 39;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof FlutterIntent)) {
                int i5 = i2 + 109;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, ((FlutterIntent) other).value)) {
                return true;
            }
            int i7 = FlutterError + 101;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final FlutterIntent copy(String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(value, "");
            FlutterIntent flutterIntent = new FlutterIntent(value);
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return flutterIntent;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 37;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ FlutterIntent copy$default(FlutterIntent flutterIntent, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 115;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 119;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                str = flutterIntent.value;
            }
            FlutterIntent flutterIntentCopy = flutterIntent.copy(str);
            int i8 = FlutterError + 19;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return flutterIntentCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    public /* synthetic */ NavigateUsing(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
