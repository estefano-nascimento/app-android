package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import androidx.view.Lifecycle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
final class BackStackRecordState implements Parcelable {
    public static final Parcelable.Creator<BackStackRecordState> CREATOR = new Parcelable.Creator<BackStackRecordState>() { // from class: androidx.fragment.app.BackStackRecordState.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ BackStackRecordState createFromParcel(Parcel parcel) {
            return new BackStackRecordState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BackStackRecordState[] newArray(int i) {
            return new BackStackRecordState[i];
        }
    };
    private static final String TAG = "FragmentManager";
    final int mBreadCrumbShortTitleRes;
    final CharSequence mBreadCrumbShortTitleText;
    final int mBreadCrumbTitleRes;
    final CharSequence mBreadCrumbTitleText;
    final int[] mCurrentMaxLifecycleStates;
    final ArrayList<String> mFragmentWhos;
    final int mIndex;
    final String mName;
    final int[] mOldMaxLifecycleStates;
    final int[] mOps;
    final boolean mReorderingAllowed;
    final ArrayList<String> mSharedElementSourceNames;
    final ArrayList<String> mSharedElementTargetNames;
    final int mTransition;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    BackStackRecordState(BackStackRecord backStackRecord) {
        int size = backStackRecord.WakelockPlusApiCodec.size();
        this.mOps = new int[size * 6];
        if (!backStackRecord.ColorUtils) {
            throw new IllegalStateException("Not on back stack");
        }
        this.mFragmentWhos = new ArrayList<>(size);
        this.mOldMaxLifecycleStates = new int[size];
        this.mCurrentMaxLifecycleStates = new int[size];
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            FragmentTransaction.Op op = backStackRecord.WakelockPlusApiCodec.get(i2);
            this.mOps[i] = op.ColorUtils;
            this.mFragmentWhos.add(op.IsEnabledMessageCompanion != null ? op.IsEnabledMessageCompanion.mWho : null);
            this.mOps[i + 1] = op.WakelockPlusApi ? 1 : 0;
            this.mOps[i + 2] = op.FlutterError;
            this.mOps[i + 3] = op.ColorUtilsCompanion;
            this.mOps[i + 4] = op.WakelockPlusApiCompanion;
            this.mOps[i + 5] = op.ToggleMessage;
            this.mOldMaxLifecycleStates[i2] = op.Messages_gKt.ordinal();
            this.mCurrentMaxLifecycleStates[i2] = op.IsEnabledMessage.ordinal();
            i2++;
            i += 6;
        }
        this.mTransition = backStackRecord.ICustomTabsCallbackStub;
        this.mName = backStackRecord.ArtificialStackFrames;
        this.mIndex = backStackRecord.IsEnabledMessage;
        this.mBreadCrumbTitleRes = backStackRecord.Messages_gKt;
        this.mBreadCrumbTitleText = backStackRecord.WakelockPlusApiCompanion;
        this.mBreadCrumbShortTitleRes = backStackRecord.ToggleMessageCompanion;
        this.mBreadCrumbShortTitleText = backStackRecord.WakelockPlusApi;
        this.mSharedElementSourceNames = backStackRecord.ICustomTabsCallbackDefault;
        this.mSharedElementTargetNames = backStackRecord.CoroutineDebuggingKt;
        this.mReorderingAllowed = backStackRecord._CREATION;
    }

    BackStackRecordState(Parcel parcel) {
        this.mOps = parcel.createIntArray();
        this.mFragmentWhos = parcel.createStringArrayList();
        this.mOldMaxLifecycleStates = parcel.createIntArray();
        this.mCurrentMaxLifecycleStates = parcel.createIntArray();
        this.mTransition = parcel.readInt();
        this.mName = parcel.readString();
        this.mIndex = parcel.readInt();
        this.mBreadCrumbTitleRes = parcel.readInt();
        this.mBreadCrumbTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mBreadCrumbShortTitleRes = parcel.readInt();
        this.mBreadCrumbShortTitleText = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.mSharedElementSourceNames = parcel.createStringArrayList();
        this.mSharedElementTargetNames = parcel.createStringArrayList();
        this.mReorderingAllowed = parcel.readInt() != 0;
    }

    public final BackStackRecord ColorUtils(FragmentManager fragmentManager) {
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        IsEnabledMessage(backStackRecord);
        backStackRecord.IsEnabledMessage = this.mIndex;
        for (int i = 0; i < this.mFragmentWhos.size(); i++) {
            String str = this.mFragmentWhos.get(i);
            if (str != null) {
                FragmentTransaction.Op op = backStackRecord.WakelockPlusApiCodec.get(i);
                FragmentStateManager fragmentStateManager = fragmentManager.ToggleMessage.IsEnabledMessage.get(str);
                op.IsEnabledMessageCompanion = fragmentStateManager != null ? fragmentStateManager.ColorUtils : null;
            }
        }
        backStackRecord.IsEnabledMessageCompanion(1);
        return backStackRecord;
    }

    final void IsEnabledMessage(BackStackRecord backStackRecord) {
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i < this.mOps.length) {
                FragmentTransaction.Op op = new FragmentTransaction.Op();
                int i3 = i + 1;
                op.ColorUtils = this.mOps[i];
                if (FragmentManager.FlutterError(2)) {
                    int i4 = this.mOps[i3];
                }
                op.Messages_gKt = Lifecycle.State.values()[this.mOldMaxLifecycleStates[i2]];
                op.IsEnabledMessage = Lifecycle.State.values()[this.mCurrentMaxLifecycleStates[i2]];
                if (this.mOps[i3] == 0) {
                    z = false;
                }
                op.WakelockPlusApi = z;
                op.FlutterError = this.mOps[i + 2];
                op.ColorUtilsCompanion = this.mOps[i + 3];
                op.WakelockPlusApiCompanion = this.mOps[i + 4];
                op.ToggleMessage = this.mOps[i + 5];
                backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = op.FlutterError;
                backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = op.ColorUtilsCompanion;
                backStackRecord.ICustomTabsCallback = op.WakelockPlusApiCompanion;
                backStackRecord._BOUNDARY = op.ToggleMessage;
                backStackRecord.IsEnabledMessage(op);
                i2++;
                i += 6;
            } else {
                backStackRecord.ICustomTabsCallbackStub = this.mTransition;
                backStackRecord.ArtificialStackFrames = this.mName;
                backStackRecord.ColorUtils = true;
                backStackRecord.Messages_gKt = this.mBreadCrumbTitleRes;
                backStackRecord.WakelockPlusApiCompanion = this.mBreadCrumbTitleText;
                backStackRecord.ToggleMessageCompanion = this.mBreadCrumbShortTitleRes;
                backStackRecord.WakelockPlusApi = this.mBreadCrumbShortTitleText;
                backStackRecord.ICustomTabsCallbackDefault = this.mSharedElementSourceNames;
                backStackRecord.CoroutineDebuggingKt = this.mSharedElementTargetNames;
                backStackRecord._CREATION = this.mReorderingAllowed;
                return;
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.mOps);
        parcel.writeStringList(this.mFragmentWhos);
        parcel.writeIntArray(this.mOldMaxLifecycleStates);
        parcel.writeIntArray(this.mCurrentMaxLifecycleStates);
        parcel.writeInt(this.mTransition);
        parcel.writeString(this.mName);
        parcel.writeInt(this.mIndex);
        parcel.writeInt(this.mBreadCrumbTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbTitleText, parcel, 0);
        parcel.writeInt(this.mBreadCrumbShortTitleRes);
        TextUtils.writeToParcel(this.mBreadCrumbShortTitleText, parcel, 0);
        parcel.writeStringList(this.mSharedElementSourceNames);
        parcel.writeStringList(this.mSharedElementTargetNames);
        parcel.writeInt(this.mReorderingAllowed ? 1 : 0);
    }
}
