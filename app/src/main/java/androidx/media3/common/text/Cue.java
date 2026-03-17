package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class Cue {

    @Deprecated
    public static final Cue ColorUtilsCompanion;
    public static final String FlutterError;
    private static final String ICustomTabsCallbackStub;
    private static final String ICustomTabsCallbackStubProxy;
    private static final String ICustomTabsCallback_Parcel;
    private static final String ICustomTabsService;
    private static final String ICustomTabsServiceDefault;
    private static final String ICustomTabsServiceStub;
    private static final String ICustomTabsServiceStubProxy;
    private static final String ICustomTabsService_Parcel;
    private static final String IEngagementSignalsCallback;
    private static final String IEngagementSignalsCallbackDefault;
    private static final String IEngagementSignalsCallbackStub;
    private static final String IEngagementSignalsCallbackStubProxy;
    private static final String IEngagementSignalsCallback_Parcel;
    private static final String IPostMessageService;
    private static final String IPostMessageServiceDefault;
    private static final String IPostMessageService_Parcel;
    private static final String ITrustedWebActivityCallback;
    static final String IsEnabledMessageCompanion;
    public final float ArtificialStackFrames;
    public final Bitmap ColorUtils;
    public final boolean CoroutineDebuggingKt;
    public final int ICustomTabsCallback;
    public final int ICustomTabsCallbackDefault;
    public final float IsEnabledMessage;
    public final float Messages_gKt;
    public final int ToggleMessage;
    public final Layout.Alignment ToggleMessageCompanion;
    public final float WakelockPlusApi;
    public final Layout.Alignment WakelockPlusApiCodec;
    public final int WakelockPlusApiCompanion;
    public final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final CharSequence WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final int WakelockPlusApiCompanioncodec2;
    public final float _BOUNDARY;
    public final int _CREATION;

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AnchorType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface LineType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface TextSizeType {
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface VerticalType {
    }

    /* synthetic */ Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6, byte b) {
        this(charSequence, alignment, alignment2, bitmap, f, i, i2, f2, i3, i4, f3, f4, f5, z, i5, i6, f6);
    }

    static {
        Builder builder = new Builder();
        builder.WakelockPlusApiCompanioncodec2 = "";
        ColorUtilsCompanion = builder.ColorUtilsCompanion();
        IPostMessageServiceDefault = Util.WakelockPlusApi(0);
        ICustomTabsCallback_Parcel = Util.WakelockPlusApi(17);
        IEngagementSignalsCallbackStubProxy = Util.WakelockPlusApi(1);
        IEngagementSignalsCallbackDefault = Util.WakelockPlusApi(2);
        IsEnabledMessageCompanion = Util.WakelockPlusApi(3);
        FlutterError = Util.WakelockPlusApi(18);
        ICustomTabsCallbackStub = Util.WakelockPlusApi(4);
        ICustomTabsServiceDefault = Util.WakelockPlusApi(5);
        ICustomTabsCallbackStubProxy = Util.WakelockPlusApi(6);
        ICustomTabsServiceStubProxy = Util.WakelockPlusApi(7);
        ICustomTabsService_Parcel = Util.WakelockPlusApi(8);
        IEngagementSignalsCallbackStub = Util.WakelockPlusApi(9);
        IPostMessageService = Util.WakelockPlusApi(10);
        IEngagementSignalsCallback = Util.WakelockPlusApi(11);
        ICustomTabsService = Util.WakelockPlusApi(12);
        IPostMessageService_Parcel = Util.WakelockPlusApi(13);
        ITrustedWebActivityCallback = Util.WakelockPlusApi(14);
        IEngagementSignalsCallback_Parcel = Util.WakelockPlusApi(15);
        ICustomTabsServiceStub = Util.WakelockPlusApi(16);
    }

    private Cue(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z, int i5, int i6, float f6) {
        if (charSequence == null) {
            Assertions.FlutterError(bitmap);
        } else {
            Assertions.ColorUtilsCompanion(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = SpannedString.valueOf(charSequence);
        } else {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = charSequence != null ? charSequence.toString() : null;
        }
        this.WakelockPlusApiCodec = alignment;
        this.ToggleMessageCompanion = alignment2;
        this.ColorUtils = bitmap;
        this.Messages_gKt = f;
        this.WakelockPlusApiCompanion = i;
        this.ToggleMessage = i2;
        this.WakelockPlusApi = f2;
        this.WakelockPlusApiCompanioncodec2 = i3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = f4;
        this.IsEnabledMessage = f5;
        this.CoroutineDebuggingKt = z;
        this.ICustomTabsCallback = i5;
        this._CREATION = i4;
        this._BOUNDARY = f3;
        this.ICustomTabsCallbackDefault = i6;
        this.ArtificialStackFrames = f6;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Cue cue = (Cue) obj;
        return TextUtils.equals(this.WakelockPlusApiCompanionExternalSyntheticLambda1, cue.WakelockPlusApiCompanionExternalSyntheticLambda1) && this.WakelockPlusApiCodec == cue.WakelockPlusApiCodec && this.ToggleMessageCompanion == cue.ToggleMessageCompanion && ((bitmap = this.ColorUtils) != null ? !((bitmap2 = cue.ColorUtils) == null || !bitmap.sameAs(bitmap2)) : cue.ColorUtils == null) && this.Messages_gKt == cue.Messages_gKt && this.WakelockPlusApiCompanion == cue.WakelockPlusApiCompanion && this.ToggleMessage == cue.ToggleMessage && this.WakelockPlusApi == cue.WakelockPlusApi && this.WakelockPlusApiCompanioncodec2 == cue.WakelockPlusApiCompanioncodec2 && this.WakelockPlusApiCompanionExternalSyntheticLambda0 == cue.WakelockPlusApiCompanionExternalSyntheticLambda0 && this.IsEnabledMessage == cue.IsEnabledMessage && this.CoroutineDebuggingKt == cue.CoroutineDebuggingKt && this.ICustomTabsCallback == cue.ICustomTabsCallback && this._CREATION == cue._CREATION && this._BOUNDARY == cue._BOUNDARY && this.ICustomTabsCallbackDefault == cue.ICustomTabsCallbackDefault && this.ArtificialStackFrames == cue.ArtificialStackFrames;
    }

    public final int hashCode() {
        return Objects.hashCode(this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCodec, this.ToggleMessageCompanion, this.ColorUtils, Float.valueOf(this.Messages_gKt), Integer.valueOf(this.WakelockPlusApiCompanion), Integer.valueOf(this.ToggleMessage), Float.valueOf(this.WakelockPlusApi), Integer.valueOf(this.WakelockPlusApiCompanioncodec2), Float.valueOf(this.WakelockPlusApiCompanionExternalSyntheticLambda0), Float.valueOf(this.IsEnabledMessage), Boolean.valueOf(this.CoroutineDebuggingKt), Integer.valueOf(this.ICustomTabsCallback), Integer.valueOf(this._CREATION), Float.valueOf(this._BOUNDARY), Integer.valueOf(this.ICustomTabsCallbackDefault), Float.valueOf(this.ArtificialStackFrames));
    }

    public static final class Builder {
        public int ArtificialStackFrames;
        public int ColorUtils;
        public float ColorUtilsCompanion;
        public Bitmap FlutterError;
        public boolean ICustomTabsCallbackDefault;
        public int IsEnabledMessage;
        public float IsEnabledMessageCompanion;
        public float Messages_gKt;
        public float ToggleMessage;
        public float ToggleMessageCompanion;
        public Layout.Alignment WakelockPlusApi;
        public Layout.Alignment WakelockPlusApiCodec;
        public int WakelockPlusApiCompanion;
        public float WakelockPlusApiCompanionExternalSyntheticLambda0;
        public int WakelockPlusApiCompanionExternalSyntheticLambda1;
        public CharSequence WakelockPlusApiCompanioncodec2;
        public int _CREATION;

        public /* synthetic */ Builder(Cue cue, byte b) {
            this(cue);
        }

        public Builder() {
            this.WakelockPlusApiCompanioncodec2 = null;
            this.FlutterError = null;
            this.WakelockPlusApiCodec = null;
            this.WakelockPlusApi = null;
            this.ColorUtilsCompanion = -3.4028235E38f;
            this.IsEnabledMessage = Integer.MIN_VALUE;
            this.ColorUtils = Integer.MIN_VALUE;
            this.ToggleMessageCompanion = -3.4028235E38f;
            this.WakelockPlusApiCompanion = Integer.MIN_VALUE;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Integer.MIN_VALUE;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = -3.4028235E38f;
            this.ToggleMessage = -3.4028235E38f;
            this.IsEnabledMessageCompanion = -3.4028235E38f;
            this.ICustomTabsCallbackDefault = false;
            this._CREATION = -16777216;
            this.ArtificialStackFrames = Integer.MIN_VALUE;
        }

        private Builder(Cue cue) {
            this.WakelockPlusApiCompanioncodec2 = cue.WakelockPlusApiCompanionExternalSyntheticLambda1;
            this.FlutterError = cue.ColorUtils;
            this.WakelockPlusApiCodec = cue.WakelockPlusApiCodec;
            this.WakelockPlusApi = cue.ToggleMessageCompanion;
            this.ColorUtilsCompanion = cue.Messages_gKt;
            this.IsEnabledMessage = cue.WakelockPlusApiCompanion;
            this.ColorUtils = cue.ToggleMessage;
            this.ToggleMessageCompanion = cue.WakelockPlusApi;
            this.WakelockPlusApiCompanion = cue.WakelockPlusApiCompanioncodec2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = cue._CREATION;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = cue._BOUNDARY;
            this.ToggleMessage = cue.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.IsEnabledMessageCompanion = cue.IsEnabledMessage;
            this.ICustomTabsCallbackDefault = cue.CoroutineDebuggingKt;
            this._CREATION = cue.ICustomTabsCallback;
            this.ArtificialStackFrames = cue.ICustomTabsCallbackDefault;
            this.Messages_gKt = cue.ArtificialStackFrames;
        }

        public final Cue ColorUtilsCompanion() {
            return new Cue(this.WakelockPlusApiCompanioncodec2, this.WakelockPlusApiCodec, this.WakelockPlusApi, this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.ToggleMessage, this.IsEnabledMessageCompanion, this.ICustomTabsCallbackDefault, this._CREATION, this.ArtificialStackFrames, this.Messages_gKt, (byte) 0);
        }
    }

    public final Bundle ColorUtils() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (charSequence != null) {
            bundle.putCharSequence(IPostMessageServiceDefault, charSequence);
            CharSequence charSequence2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListColorUtilsCompanion = CustomSpanBundler.ColorUtilsCompanion((Spanned) charSequence2);
                if (!arrayListColorUtilsCompanion.isEmpty()) {
                    bundle.putParcelableArrayList(ICustomTabsCallback_Parcel, arrayListColorUtilsCompanion);
                }
            }
        }
        bundle.putSerializable(IEngagementSignalsCallbackStubProxy, this.WakelockPlusApiCodec);
        bundle.putSerializable(IEngagementSignalsCallbackDefault, this.ToggleMessageCompanion);
        bundle.putFloat(ICustomTabsCallbackStub, this.Messages_gKt);
        bundle.putInt(ICustomTabsServiceDefault, this.WakelockPlusApiCompanion);
        bundle.putInt(ICustomTabsCallbackStubProxy, this.ToggleMessage);
        bundle.putFloat(ICustomTabsServiceStubProxy, this.WakelockPlusApi);
        bundle.putInt(ICustomTabsService_Parcel, this.WakelockPlusApiCompanioncodec2);
        bundle.putInt(IEngagementSignalsCallbackStub, this._CREATION);
        bundle.putFloat(IPostMessageService, this._BOUNDARY);
        bundle.putFloat(IEngagementSignalsCallback, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        bundle.putFloat(ICustomTabsService, this.IsEnabledMessage);
        bundle.putBoolean(ITrustedWebActivityCallback, this.CoroutineDebuggingKt);
        bundle.putInt(IPostMessageService_Parcel, this.ICustomTabsCallback);
        bundle.putInt(IEngagementSignalsCallback_Parcel, this.ICustomTabsCallbackDefault);
        bundle.putFloat(ICustomTabsServiceStub, this.ArtificialStackFrames);
        return bundle;
    }

    public static Cue ColorUtilsCompanion(Bundle bundle) {
        Builder builder = new Builder();
        CharSequence charSequence = bundle.getCharSequence(IPostMessageServiceDefault);
        if (charSequence != null) {
            builder.WakelockPlusApiCompanioncodec2 = charSequence;
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(ICustomTabsCallback_Parcel);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    CustomSpanBundler.ColorUtils((Bundle) it.next(), spannableStringValueOf);
                }
                builder.WakelockPlusApiCompanioncodec2 = spannableStringValueOf;
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(IEngagementSignalsCallbackStubProxy);
        if (alignment != null) {
            builder.WakelockPlusApiCodec = alignment;
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(IEngagementSignalsCallbackDefault);
        if (alignment2 != null) {
            builder.WakelockPlusApi = alignment2;
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(IsEnabledMessageCompanion);
        if (bitmap == null) {
            byte[] byteArray = bundle.getByteArray(FlutterError);
            if (byteArray != null) {
                builder.FlutterError = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
            }
        } else {
            builder.FlutterError = bitmap;
        }
        String str = ICustomTabsCallbackStub;
        if (bundle.containsKey(str)) {
            String str2 = ICustomTabsServiceDefault;
            if (bundle.containsKey(str2)) {
                float f = bundle.getFloat(str);
                int i = bundle.getInt(str2);
                builder.ColorUtilsCompanion = f;
                builder.IsEnabledMessage = i;
            }
        }
        String str3 = ICustomTabsCallbackStubProxy;
        if (bundle.containsKey(str3)) {
            builder.ColorUtils = bundle.getInt(str3);
        }
        String str4 = ICustomTabsServiceStubProxy;
        if (bundle.containsKey(str4)) {
            builder.ToggleMessageCompanion = bundle.getFloat(str4);
        }
        String str5 = ICustomTabsService_Parcel;
        if (bundle.containsKey(str5)) {
            builder.WakelockPlusApiCompanion = bundle.getInt(str5);
        }
        String str6 = IPostMessageService;
        if (bundle.containsKey(str6)) {
            String str7 = IEngagementSignalsCallbackStub;
            if (bundle.containsKey(str7)) {
                float f2 = bundle.getFloat(str6);
                int i2 = bundle.getInt(str7);
                builder.WakelockPlusApiCompanionExternalSyntheticLambda0 = f2;
                builder.WakelockPlusApiCompanionExternalSyntheticLambda1 = i2;
            }
        }
        String str8 = IEngagementSignalsCallback;
        if (bundle.containsKey(str8)) {
            builder.ToggleMessage = bundle.getFloat(str8);
        }
        String str9 = ICustomTabsService;
        if (bundle.containsKey(str9)) {
            builder.IsEnabledMessageCompanion = bundle.getFloat(str9);
        }
        String str10 = IPostMessageService_Parcel;
        if (bundle.containsKey(str10)) {
            builder._CREATION = bundle.getInt(str10);
            builder.ICustomTabsCallbackDefault = true;
        }
        if (!bundle.getBoolean(ITrustedWebActivityCallback, false)) {
            builder.ICustomTabsCallbackDefault = false;
        }
        String str11 = IEngagementSignalsCallback_Parcel;
        if (bundle.containsKey(str11)) {
            builder.ArtificialStackFrames = bundle.getInt(str11);
        }
        String str12 = ICustomTabsServiceStub;
        if (bundle.containsKey(str12)) {
            builder.Messages_gKt = bundle.getFloat(str12);
        }
        return builder.ColorUtilsCompanion();
    }
}
