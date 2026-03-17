package br.com.xpinc.financecomponenents.feedback.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ!\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u000f\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001e"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "FlutterError", "()V", "ColorUtilsCompanion", "Landroid/graphics/drawable/Drawable;", "IsEnabledMessage", "()Landroid/graphics/drawable/Drawable;", "IsEnabledMessageCompanion", "", "p0", "p1", "ColorUtils", "(II)Landroid/graphics/drawable/Drawable;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "value", "state", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "getState", "()Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "setState", "(Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;)V", "Lbr/com/xpinc/financecomponenents/databinding/SimpleFeedbackViewBinding;", "Lbr/com/xpinc/financecomponenents/databinding/SimpleFeedbackViewBinding;", "Companion", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleFeedbackView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private SimpleFeedbackViewBinding IsEnabledMessageCompanion;
    private State state;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleFeedbackView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.state = new State.Loading(null, 1, 0 == true ? 1 : 0);
        SimpleFeedbackViewBinding simpleFeedbackViewBindingIsEnabledMessageCompanion = SimpleFeedbackViewBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(simpleFeedbackViewBindingIsEnabledMessageCompanion, "");
        this.IsEnabledMessageCompanion = simpleFeedbackViewBindingIsEnabledMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessage", "Loading", "Error", "Success", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Error;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Loading;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class State {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Loading;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Loading extends State {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            private final String FlutterError;

            private Loading(String str) {
                super(str, null);
                this.FlutterError = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Loading(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = ColorUtils;
                    int i3 = i2 + 77;
                    ColorUtilsCompanion = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i4 = 65 / 0;
                    }
                    int i5 = i2 + 117;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 2 % 2;
                    }
                    str = null;
                }
                this(str);
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                StringBuilder sb = new StringBuilder("Loading(FlutterError=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = ColorUtils + 37;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                String str = this.FlutterError;
                if (str == null) {
                    int i2 = ColorUtils + 5;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    iHashCode = 0;
                } else {
                    iHashCode = str.hashCode();
                }
                int i4 = ColorUtils + 65;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return iHashCode;
                }
                throw null;
            }

            @Override // br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State
            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String str = this.FlutterError;
                int i5 = i2 + 37;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (p0 instanceof Loading) {
                    if (!(!Intrinsics.areEqual(this.FlutterError, ((Loading) p0).FlutterError))) {
                        return true;
                    }
                    int i2 = ColorUtils + 89;
                    ColorUtilsCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                int i4 = ColorUtils;
                int i5 = i4 + 37;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                int i7 = i4 + 125;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }

            public Loading() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        private State(String str) {
            this.IsEnabledMessage = str;
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Error;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Error extends State {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final String ColorUtils;

            private Error(String str) {
                super(str, null);
                this.ColorUtils = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Error(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessage + 59;
                    ColorUtilsCompanion = i2 % 128;
                    Object obj = null;
                    if (i2 % 2 != 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i3 = 2 % 2;
                    str = null;
                }
                this(str);
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtils;
                StringBuilder sb = new StringBuilder("Error(ColorUtils=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage;
                int i3 = i2 + 23;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                String str = this.ColorUtils;
                if (str != null) {
                    return str.hashCode();
                }
                int i4 = i2 + 29;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return 0;
            }

            @Override // br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State
            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.ColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 91;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                if (this == p0) {
                    int i5 = i3 + 51;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return true;
                }
                if (!(p0 instanceof Error) || !Intrinsics.areEqual(this.ColorUtils, ((Error) p0).ColorUtils)) {
                    return false;
                }
                int i7 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 != 0) {
                    return true;
                }
                throw null;
            }

            public Error() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State$Success;", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Success extends State {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final String FlutterError;

            private Success(String str) {
                super(str, null);
                this.FlutterError = str;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Success(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                if ((i & 1) != 0) {
                    int i2 = IsEnabledMessage + 79;
                    IsEnabledMessageCompanion = i2 % 128;
                    Object obj = null;
                    if (i2 % 2 == 0) {
                        obj.hashCode();
                        throw null;
                    }
                    int i3 = 2 % 2;
                    str = null;
                }
                this(str);
            }

            public final String toString() {
                int i = 2 % 2;
                String str = this.FlutterError;
                StringBuilder sb = new StringBuilder("Success(FlutterError=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = IsEnabledMessage + 53;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return string;
                }
                throw null;
            }

            public final int hashCode() {
                String str;
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 101;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    str = this.FlutterError;
                    int i3 = 58 / 0;
                    if (str == null) {
                        return 0;
                    }
                } else {
                    str = this.FlutterError;
                    if (str == null) {
                        return 0;
                    }
                }
                int iHashCode = str.hashCode();
                int i4 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            @Override // br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State
            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 95;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                String str = this.FlutterError;
                if (i3 == 0) {
                    int i4 = 92 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 27;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                if (i2 % 2 != 0) {
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (p0 instanceof Success) {
                    return Intrinsics.areEqual(this.FlutterError, ((Success) p0).FlutterError);
                }
                int i4 = i3 + 107;
                IsEnabledMessageCompanion = i4 % 128;
                return i4 % 2 == 0;
            }

            public Success() {
                this(null, 1, 0 == true ? 1 : 0);
            }
        }

        public String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.IsEnabledMessage;
            int i5 = i3 + 69;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 18 / 0;
            }
            return str;
        }

        public /* synthetic */ State(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    public final void setState(State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(state, "");
            this.state = state;
            FlutterError();
            ColorUtilsCompanion();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(state, "");
        this.state = state;
        FlutterError();
        ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
    
        if ((r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Error) == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        r7.IsEnabledMessageCompanion.FlutterError.setVisibility(8);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setVisibility(0);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setImageDrawable(IsEnabledMessageCompanion());
        r1 = br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.IsEnabledMessageCompanion + 37;
        br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if ((r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Success) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        r1 = r1 + 95;
        br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.IsEnabledMessageCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        if ((r1 % 2) == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r7.IsEnabledMessageCompanion.FlutterError.setVisibility(37);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setVisibility(0);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setImageDrawable(IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r7.IsEnabledMessageCompanion.FlutterError.setVisibility(8);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setVisibility(0);
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setImageDrawable(IsEnabledMessage());
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0097, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009d, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if ((r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Loading) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if ((r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Loading) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        r7.IsEnabledMessageCompanion.ColorUtilsCompanion.setVisibility(8);
        r7.IsEnabledMessageCompanion.FlutterError.setVisibility(0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void FlutterError() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.ColorUtils
            int r2 = r1 + 59
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 8
            r4 = 0
            if (r2 == 0) goto L1a
            br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView$State r2 = r7.state
            boolean r5 = r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Loading
            int r6 = r4 / r4
            if (r5 == 0) goto L2f
            goto L20
        L1a:
            br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView$State r2 = r7.state
            boolean r5 = r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Loading
            if (r5 == 0) goto L2f
        L20:
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r0 = r0.ColorUtilsCompanion
            r0.setVisibility(r3)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            com.xpinc.soma.progress.SomaProgressView r0 = r0.FlutterError
            r0.setVisibility(r4)
            return
        L2f:
            boolean r5 = r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Error
            r6 = 37
            if (r5 == 0) goto L57
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r1 = r7.IsEnabledMessageCompanion
            com.xpinc.soma.progress.SomaProgressView r1 = r1.FlutterError
            r1.setVisibility(r3)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r1 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            r1.setVisibility(r4)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r1 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r1 = r1.ColorUtilsCompanion
            android.graphics.drawable.Drawable r2 = r7.IsEnabledMessageCompanion()
            r1.setImageDrawable(r2)
            int r1 = br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.IsEnabledMessageCompanion
            int r1 = r1 + r6
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.ColorUtils = r2
            int r1 = r1 % r0
            return
        L57:
            boolean r2 = r2 instanceof br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.State.Success
            if (r2 == 0) goto L98
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L7e
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            com.xpinc.soma.progress.SomaProgressView r0 = r0.FlutterError
            r0.setVisibility(r6)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r0 = r0.ColorUtilsCompanion
            r0.setVisibility(r4)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r0 = r0.ColorUtilsCompanion
            android.graphics.drawable.Drawable r1 = r7.IsEnabledMessage()
            r0.setImageDrawable(r1)
            return
        L7e:
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            com.xpinc.soma.progress.SomaProgressView r0 = r0.FlutterError
            r0.setVisibility(r3)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r0 = r0.ColorUtilsCompanion
            r0.setVisibility(r4)
            br.com.xpinc.financecomponenents.databinding.SimpleFeedbackViewBinding r0 = r7.IsEnabledMessageCompanion
            android.widget.ImageView r0 = r0.ColorUtilsCompanion
            android.graphics.drawable.Drawable r1 = r7.IsEnabledMessage()
            r0.setImageDrawable(r1)
            return
        L98:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.feedback.component.SimpleFeedbackView.FlutterError():void");
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = this.state.FlutterError();
        if (strFlutterError != null) {
            int i4 = ColorUtils + 21;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion.setText(strFlutterError);
        }
    }

    private final Drawable IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Drawable drawableColorUtils = ColorUtils(R.drawable.WakelockPlusApiCodec, R.color.IsEnabledMessage);
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return drawableColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Drawable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.drawable.Messages_gKt;
        if (i3 != 0) {
            return ColorUtils(i4, R.color.IsEnabledMessageCompanion);
        }
        ColorUtils(i4, R.color.IsEnabledMessageCompanion);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final Drawable ColorUtils(int p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            AppCompatResources.ColorUtilsCompanion(getContext(), p0);
            obj.hashCode();
            throw null;
        }
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), p0);
        if (drawableColorUtilsCompanion == null) {
            return null;
        }
        int i3 = IsEnabledMessageCompanion + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Drawable drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(drawableColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(drawableWakelockPlusApi, "");
        DrawableCompat.ColorUtils(drawableWakelockPlusApi, ContextCompat.getColor(getContext(), p1));
        int i5 = IsEnabledMessageCompanion + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return drawableWakelockPlusApi;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView;", "p0", "Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;", "p1", "", "FlutterError", "(Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView;Lbr/com/xpinc/financecomponenents/feedback/component/SimpleFeedbackView$State;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @BindingAdapter({"state"})
        @JvmStatic
        public static void FlutterError(SimpleFeedbackView p0, State p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = FlutterError + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                p0.setState(p1);
            }
            int i4 = FlutterError + 41;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final State getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        State state = this.state;
        int i5 = i3 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        throw null;
    }

    @BindingAdapter({"state"})
    @JvmStatic
    public static final void setSimpleFeedbackViewState(SimpleFeedbackView simpleFeedbackView, State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(simpleFeedbackView, state);
        if (i3 != 0) {
            throw null;
        }
    }

    static {
        int i = ColorUtilsCompanion + 71;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
