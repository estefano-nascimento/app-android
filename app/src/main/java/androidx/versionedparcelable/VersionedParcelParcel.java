package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.collection.ArrayMap;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class VersionedParcelParcel extends VersionedParcel {
    private final int IsEnabledMessage;
    private int IsEnabledMessageCompanion;
    private int Messages_gKt;
    private int ToggleMessage;
    private final SparseIntArray ToggleMessageCompanion;
    private final int WakelockPlusApi;
    private final Parcel WakelockPlusApiCompanion;
    private final String WakelockPlusApiCompanioncodec2;

    VersionedParcelParcel(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new ArrayMap(), new ArrayMap(), new ArrayMap());
    }

    private VersionedParcelParcel(Parcel parcel, int i, int i2, String str, ArrayMap<String, Method> arrayMap, ArrayMap<String, Method> arrayMap2, ArrayMap<String, Class> arrayMap3) {
        super(arrayMap, arrayMap2, arrayMap3);
        this.ToggleMessageCompanion = new SparseIntArray();
        this.IsEnabledMessageCompanion = -1;
        this.ToggleMessage = -1;
        this.WakelockPlusApiCompanion = parcel;
        this.WakelockPlusApi = i;
        this.IsEnabledMessage = i2;
        this.Messages_gKt = i;
        this.WakelockPlusApiCompanioncodec2 = str;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean FlutterError(int i) {
        while (this.Messages_gKt < this.IsEnabledMessage) {
            int i2 = this.ToggleMessage;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.WakelockPlusApiCompanion.setDataPosition(this.Messages_gKt);
            int i3 = this.WakelockPlusApiCompanion.readInt();
            this.ToggleMessage = this.WakelockPlusApiCompanion.readInt();
            this.Messages_gKt += i3;
        }
        return this.ToggleMessage == i;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(int i) {
        ColorUtils();
        this.IsEnabledMessageCompanion = i;
        this.ToggleMessageCompanion.put(i, this.WakelockPlusApiCompanion.dataPosition());
        this.WakelockPlusApiCompanion.writeInt(0);
        this.WakelockPlusApiCompanion.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils() {
        int i = this.IsEnabledMessageCompanion;
        if (i >= 0) {
            int i2 = this.ToggleMessageCompanion.get(i);
            int iDataPosition = this.WakelockPlusApiCompanion.dataPosition();
            this.WakelockPlusApiCompanion.setDataPosition(i2);
            this.WakelockPlusApiCompanion.writeInt(iDataPosition - i2);
            this.WakelockPlusApiCompanion.setDataPosition(iDataPosition);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final VersionedParcel ColorUtilsCompanion() {
        Parcel parcel = this.WakelockPlusApiCompanion;
        int iDataPosition = parcel.dataPosition();
        int i = this.Messages_gKt;
        if (i == this.WakelockPlusApi) {
            i = this.IsEnabledMessage;
        }
        int i2 = i;
        StringBuilder sb = new StringBuilder();
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append("  ");
        return new VersionedParcelParcel(parcel, iDataPosition, i2, sb.toString(), this.ColorUtils, this.FlutterError, this.ColorUtilsCompanion);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(byte[] bArr) {
        if (bArr != null) {
            this.WakelockPlusApiCompanion.writeInt(bArr.length);
            this.WakelockPlusApiCompanion.writeByteArray(bArr);
        } else {
            this.WakelockPlusApiCompanion.writeInt(-1);
        }
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils(int i) {
        this.WakelockPlusApiCompanion.writeInt(i);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void ColorUtils(String str) {
        this.WakelockPlusApiCompanion.writeString(str);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessage(Parcelable parcelable) {
        this.WakelockPlusApiCompanion.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final void IsEnabledMessageCompanion(boolean z) {
        this.WakelockPlusApiCompanion.writeInt(z ? 1 : 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final void IsEnabledMessageCompanion(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.WakelockPlusApiCompanion, 0);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    protected final CharSequence Messages_gKt() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.WakelockPlusApiCompanion);
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final int ToggleMessageCompanion() {
        return this.WakelockPlusApiCompanion.readInt();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final String ToggleMessage() {
        return this.WakelockPlusApiCompanion.readString();
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final byte[] IsEnabledMessageCompanion() {
        int i = this.WakelockPlusApiCompanion.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.WakelockPlusApiCompanion.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final <T extends Parcelable> T WakelockPlusApi() {
        return (T) this.WakelockPlusApiCompanion.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.VersionedParcel
    public final boolean IsEnabledMessage() {
        return this.WakelockPlusApiCompanion.readInt() != 0;
    }
}
