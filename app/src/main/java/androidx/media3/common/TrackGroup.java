package androidx.media3.common;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class TrackGroup {
    private static final String FlutterError = Util.WakelockPlusApi(0);
    private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(1);
    public final int ColorUtils;
    public final String ColorUtilsCompanion;
    public final int IsEnabledMessage;
    public final Format[] IsEnabledMessageCompanion;
    private int ToggleMessage;

    public TrackGroup(Format... formatArr) {
        this("", formatArr);
    }

    public TrackGroup(String str, Format... formatArr) {
        int i = 1;
        Assertions.ColorUtilsCompanion(formatArr.length > 0);
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessageCompanion = formatArr;
        this.IsEnabledMessage = formatArr.length;
        int iIsEnabledMessageCompanion = MimeTypes.IsEnabledMessageCompanion(formatArr[0].MediaBrowserCompatApi21Impl);
        this.ColorUtils = iIsEnabledMessageCompanion == -1 ? MimeTypes.IsEnabledMessageCompanion(formatArr[0].IPostMessageService_Parcel) : iIsEnabledMessageCompanion;
        String str2 = formatArr[0].INotificationSideChannel_Parcel;
        str2 = (str2 == null || str2.equals(com.appsamurai.storyly.exoplayer2.common.C.LANGUAGE_UNDETERMINED)) ? "" : str2;
        int i2 = formatArr[0].write | 16384;
        while (true) {
            Format[] formatArr2 = this.IsEnabledMessageCompanion;
            if (i >= formatArr2.length) {
                return;
            }
            String str3 = formatArr2[i].INotificationSideChannel_Parcel;
            if (!str2.equals((str3 == null || str3.equals(com.appsamurai.storyly.exoplayer2.common.C.LANGUAGE_UNDETERMINED)) ? "" : str3)) {
                ColorUtilsCompanion("languages", this.IsEnabledMessageCompanion[0].INotificationSideChannel_Parcel, this.IsEnabledMessageCompanion[i].INotificationSideChannel_Parcel, i);
                return;
            } else {
                if (i2 != (this.IsEnabledMessageCompanion[i].write | 16384)) {
                    ColorUtilsCompanion("role flags", Integer.toBinaryString(this.IsEnabledMessageCompanion[0].write), Integer.toBinaryString(this.IsEnabledMessageCompanion[i].write), i);
                    return;
                }
                i++;
            }
        }
    }

    public final int hashCode() {
        if (this.ToggleMessage == 0) {
            this.ToggleMessage = ((this.ColorUtilsCompanion.hashCode() + 527) * 31) + Arrays.hashCode(this.IsEnabledMessageCompanion);
        }
        return this.ToggleMessage;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.ColorUtilsCompanion.equals(trackGroup.ColorUtilsCompanion) && Arrays.equals(this.IsEnabledMessageCompanion, trackGroup.IsEnabledMessageCompanion);
    }

    public final Bundle FlutterError() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(this.IsEnabledMessageCompanion.length);
        for (Format format : this.IsEnabledMessageCompanion) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(Format.WakelockPlusApiCodec, format.ITrustedWebActivityServiceStub);
            bundle2.putString(Format.WakelockPlusApiCompanionExternalSyntheticLambda0, format.ITrustedWebActivityService_Parcel);
            bundle2.putParcelableArrayList(Format.ArtificialStackFrames, BundleCollectionUtil.IsEnabledMessage(format.ITrustedWebActivityServiceStubProxy, new Function() { // from class: androidx.media3.common.Format$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    Label label = (Label) obj;
                    Bundle bundle3 = new Bundle();
                    String str = label.FlutterError;
                    if (str != null) {
                        bundle3.putString(Label.ColorUtils, str);
                    }
                    bundle3.putString(Label.IsEnabledMessageCompanion, label.IsEnabledMessage);
                    return bundle3;
                }
            }));
            bundle2.putString(Format._BOUNDARY, format.INotificationSideChannel_Parcel);
            bundle2.putInt(Format.ICustomTabsServiceStubProxy, format.MediaBrowserCompatCallbackHandler);
            bundle2.putInt(Format.ICustomTabsServiceDefault, format.write);
            bundle2.putInt(Format.ColorUtilsCompanion, format.IEngagementSignalsCallback_Parcel);
            bundle2.putInt(Format.CoroutineDebuggingKt, format.IconCompatParcelizer);
            bundle2.putString(Format.FlutterError, format.IPostMessageServiceStub);
            bundle2.putString(Format.WakelockPlusApi, format.IPostMessageService_Parcel);
            bundle2.putString(Format.ICustomTabsCallback_Parcel, format.MediaBrowserCompatApi21Impl);
            bundle2.putInt(Format._CREATION, format.RemoteActionCompatParcelizer);
            for (int i = 0; i < format.INotificationSideChannelDefault.size(); i++) {
                bundle2.putByteArray(Format.IsEnabledMessageCompanion(i), format.INotificationSideChannelDefault.get(i));
            }
            bundle2.putParcelable(Format.ToggleMessageCompanion, format.ITrustedWebActivityService);
            bundle2.putLong(Format.IEngagementSignalsCallback, format.MediaBrowserCompat);
            bundle2.putInt(Format.IEngagementSignalsCallbackStub, format.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            bundle2.putInt(Format.WakelockPlusApiCompanioncodec2, format.INotificationSideChannel);
            bundle2.putFloat(Format.WakelockPlusApiCompanionExternalSyntheticLambda1, format.ITrustedWebActivityServiceDefault);
            bundle2.putInt(Format.ICustomTabsCallbackStubProxy, format.AudioAttributesImplApi21Parcelizer);
            bundle2.putFloat(Format.ICustomTabsCallback, format.AudioAttributesCompatParcelizer);
            bundle2.putByteArray(Format.ICustomTabsService, format.AudioAttributesImplApi26Parcelizer);
            bundle2.putInt(Format.IEngagementSignalsCallbackDefault, format.MediaBrowserCompatConnectionCallback);
            ColorInfo colorInfo = format.ITrustedWebActivityCallbackDefault;
            if (colorInfo != null) {
                String str = Format.ColorUtils;
                Bundle bundle3 = new Bundle();
                bundle3.putInt(ColorInfo.FlutterError, colorInfo.WakelockPlusApiCompanioncodec2);
                bundle3.putInt(ColorInfo.IsEnabledMessage, colorInfo.ToggleMessageCompanion);
                bundle3.putInt(ColorInfo.ColorUtilsCompanion, colorInfo.WakelockPlusApiCodec);
                bundle3.putByteArray(ColorInfo.IsEnabledMessageCompanion, colorInfo.ArtificialStackFrames);
                bundle3.putInt(ColorInfo.ToggleMessage, colorInfo.WakelockPlusApiCompanionExternalSyntheticLambda0);
                bundle3.putInt(ColorInfo.ColorUtils, colorInfo.Messages_gKt);
                bundle2.putBundle(str, bundle3);
            }
            bundle2.putInt(Format.IsEnabledMessageCompanion, format.IPostMessageService);
            bundle2.putInt(Format.ICustomTabsCallbackStub, format.AudioAttributesImplBaseParcelizer);
            bundle2.putInt(Format.ICustomTabsCallbackDefault, format.read);
            bundle2.putInt(Format.ToggleMessage, format.ITrustedWebActivityCallbackStubProxy);
            bundle2.putInt(Format.WakelockPlusApiCompanion, format.ITrustedWebActivityCallbackStub);
            bundle2.putInt(Format.IsEnabledMessage, format.IPostMessageServiceDefault);
            bundle2.putInt(Format.ICustomTabsService_Parcel, format.MediaBrowserCompatItemCallback);
            bundle2.putInt(Format.ICustomTabsServiceStub, format.MediaBrowserCompatCustomActionCallback);
            bundle2.putInt(Format.Messages_gKt, format.ITrustedWebActivityCallback);
            arrayList.add(bundle2);
        }
        bundle.putParcelableArrayList(FlutterError, arrayList);
        bundle.putString(WakelockPlusApiCompanion, this.ColorUtilsCompanion);
        return bundle;
    }

    public static TrackGroup IsEnabledMessageCompanion(Bundle bundle) {
        ImmutableList immutableListIsEnabledMessageCompanion;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(FlutterError);
        if (parcelableArrayList == null) {
            immutableListIsEnabledMessageCompanion = ImmutableList.of();
        } else {
            immutableListIsEnabledMessageCompanion = BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.common.TrackGroup$$ExternalSyntheticLambda0
                @Override // com.google.common.base.Function
                public final Object apply(Object obj) {
                    return Format.ColorUtils((Bundle) obj);
                }
            }, parcelableArrayList);
        }
        return new TrackGroup(bundle.getString(WakelockPlusApiCompanion, ""), (Format[]) immutableListIsEnabledMessageCompanion.toArray(new Format[0]));
    }

    private static void ColorUtilsCompanion(String str, String str2, String str3, int i) {
        StringBuilder sb = new StringBuilder("Different ");
        sb.append(str);
        sb.append(" combined in one TrackGroup: '");
        sb.append(str2);
        sb.append("' (track 0) and '");
        sb.append(str3);
        sb.append("' (track ");
        sb.append(i);
        sb.append(")");
        Log.ColorUtilsCompanion("TrackGroup", "", new IllegalStateException(sb.toString()));
    }
}
