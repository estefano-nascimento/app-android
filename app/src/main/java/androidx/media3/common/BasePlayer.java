package androidx.media3.common;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BasePlayer implements Player {
    protected final Timeline.Window IsEnabledMessageCompanion = new Timeline.Window();

    public abstract void FlutterError(int i, long j, int i2, boolean z);

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessageCompanion(MediaItem mediaItem) {
        ColorUtils(ImmutableList.of(mediaItem), true);
    }

    @Override // androidx.media3.common.Player
    public final void ToggleMessageCompanion() {
        IsEnabledMessageCompanion(true);
    }

    @Override // androidx.media3.common.Player
    public final void WakelockPlusApiCompanion() {
        IsEnabledMessageCompanion(false);
    }

    @Override // androidx.media3.common.Player
    public final void ToggleMessage() {
        FlutterError(WakelockPlusApiCompanionExternalSyntheticLambda1(), com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, 4, false);
    }

    @Override // androidx.media3.common.Player
    public final boolean IsEnabledMessageCompanion() {
        return IEngagementSignalsCallbackStub() != -1;
    }

    @Override // androidx.media3.common.Player
    public final void FlutterError(int i, long j) {
        FlutterError(i, j, 10, false);
    }

    private int IEngagementSignalsCallbackStub() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        if (timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0) {
            return -1;
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
        if (iICustomTabsService_Parcel == 1) {
            iICustomTabsService_Parcel = 0;
        }
        return timelineICustomTabsCallbackDefault.FlutterError(iWakelockPlusApiCompanionExternalSyntheticLambda1, iICustomTabsService_Parcel, ICustomTabsServiceStub());
    }

    @Override // androidx.media3.common.Player
    public final int FlutterError() {
        return ICustomTabsCallbackDefault().IsEnabledMessage();
    }

    @Override // androidx.media3.common.Player
    public final boolean ColorUtilsCompanion() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        return timelineICustomTabsCallbackDefault.IsEnabledMessage() != 0 && timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).WakelockPlusApi;
    }

    @Override // androidx.media3.common.Player
    public final boolean Messages_gKt() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        return (timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0 || timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).ToggleMessage == null) ? false : true;
    }

    @Override // androidx.media3.common.Player
    public final boolean WakelockPlusApi() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        return timelineICustomTabsCallbackDefault.IsEnabledMessage() != 0 && timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).WakelockPlusApiCompanion;
    }

    public final long ColorUtils() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        return timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0 ? com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET : Util.ColorUtils(timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda1(), this.IsEnabledMessageCompanion, 0L).ColorUtils);
    }

    @Override // androidx.media3.common.Player
    public final boolean IsEnabledMessage() {
        Timeline timelineICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
        if (timelineICustomTabsCallbackDefault.IsEnabledMessage() == 0) {
            return false;
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
        int iICustomTabsService_Parcel = ICustomTabsService_Parcel();
        if (iICustomTabsService_Parcel == 1) {
            iICustomTabsService_Parcel = 0;
        }
        return timelineICustomTabsCallbackDefault.IsEnabledMessageCompanion(iWakelockPlusApiCompanionExternalSyntheticLambda1, iICustomTabsService_Parcel, ICustomTabsServiceStub()) != -1;
    }

    @Override // androidx.media3.common.Player
    public final void IsEnabledMessage(long j) {
        FlutterError(WakelockPlusApiCompanionExternalSyntheticLambda1(), j, 5, false);
    }

    @Override // androidx.media3.common.Player
    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int iIEngagementSignalsCallbackStub = IEngagementSignalsCallbackStub();
        if (iIEngagementSignalsCallbackStub != -1) {
            if (iIEngagementSignalsCallbackStub == WakelockPlusApiCompanionExternalSyntheticLambda1()) {
                FlutterError(WakelockPlusApiCompanionExternalSyntheticLambda1(), com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, 8, true);
                return;
            } else {
                FlutterError(iIEngagementSignalsCallbackStub, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, 8, false);
                return;
            }
        }
        FlutterError(-1, com.appsamurai.storyly.exoplayer2.common.C.TIME_UNSET, 8, false);
    }
}
