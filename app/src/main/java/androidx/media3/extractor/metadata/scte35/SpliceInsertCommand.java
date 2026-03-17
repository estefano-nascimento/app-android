package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.primitives.SignedBytes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new Parcelable.Creator<SpliceInsertCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceInsertCommand.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SpliceInsertCommand[] newArray(int i) {
            return new SpliceInsertCommand[i];
        }
    };
    public final boolean autoReturn;
    public final int availNum;
    public final int availsExpected;
    public final long breakDurationUs;
    public final List<ComponentSplice> componentSpliceList;
    public final boolean outOfNetworkIndicator;
    public final boolean programSpliceFlag;
    public final long programSplicePlaybackPositionUs;
    public final long programSplicePts;
    public final boolean spliceEventCancelIndicator;
    public final long spliceEventId;
    public final boolean spliceImmediateFlag;
    public final int uniqueProgramId;

    private SpliceInsertCommand(long j, boolean z, boolean z2, boolean z3, boolean z4, long j2, long j3, List<ComponentSplice> list, boolean z5, long j4, int i, int i2, int i3) {
        this.spliceEventId = j;
        this.spliceEventCancelIndicator = z;
        this.outOfNetworkIndicator = z2;
        this.programSpliceFlag = z3;
        this.spliceImmediateFlag = z4;
        this.programSplicePts = j2;
        this.programSplicePlaybackPositionUs = j3;
        this.componentSpliceList = Collections.unmodifiableList(list);
        this.autoReturn = z5;
        this.breakDurationUs = j4;
        this.uniqueProgramId = i;
        this.availNum = i2;
        this.availsExpected = i3;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.spliceEventId = parcel.readLong();
        this.spliceEventCancelIndicator = parcel.readByte() == 1;
        this.outOfNetworkIndicator = parcel.readByte() == 1;
        this.programSpliceFlag = parcel.readByte() == 1;
        this.spliceImmediateFlag = parcel.readByte() == 1;
        this.programSplicePts = parcel.readLong();
        this.programSplicePlaybackPositionUs = parcel.readLong();
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(ComponentSplice.FlutterError(parcel));
        }
        this.componentSpliceList = Collections.unmodifiableList(arrayList);
        this.autoReturn = parcel.readByte() == 1;
        this.breakDurationUs = parcel.readLong();
        this.uniqueProgramId = parcel.readInt();
        this.availNum = parcel.readInt();
        this.availsExpected = parcel.readInt();
    }

    static SpliceInsertCommand IsEnabledMessageCompanion(ParsableByteArray parsableByteArray, long j, TimestampAdjuster timestampAdjuster) {
        List list;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        boolean z4;
        int i2;
        long j3;
        int i3;
        boolean z5;
        boolean z6;
        long jICustomTabsCallbackDefault;
        boolean z7;
        long jIsEnabledMessage;
        long jICustomTabsCallbackDefault2 = parsableByteArray.ICustomTabsCallbackDefault();
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i4 = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i4 + 1;
        boolean z8 = (bArr[i4] & 128) != 0;
        List listEmptyList = Collections.emptyList();
        if (z8) {
            list = listEmptyList;
            i = 0;
            z = false;
            z2 = false;
            j2 = C.TIME_UNSET;
            z3 = false;
            z4 = false;
            i2 = 0;
            j3 = C.TIME_UNSET;
            i3 = 0;
        } else {
            byte[] bArr2 = parsableByteArray.IsEnabledMessage;
            int i5 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i5 + 1;
            byte b = bArr2[i5];
            boolean z9 = (b & 128) != 0;
            boolean z10 = (b & SignedBytes.MAX_POWER_OF_TWO) != 0;
            boolean z11 = (b & 32) != 0;
            boolean z12 = (b & 16) != 0;
            long jIsEnabledMessage2 = (!z10 || z12) ? C.TIME_UNSET : TimeSignalCommand.IsEnabledMessage(parsableByteArray, j);
            if (z10) {
                z5 = z12;
            } else {
                byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                int i6 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i6 + 1;
                int i7 = bArr3[i6] & 255;
                ArrayList arrayList = new ArrayList(i7);
                int i8 = 0;
                while (i8 < i7) {
                    byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                    int i9 = parsableByteArray.ColorUtils;
                    int i10 = i7;
                    parsableByteArray.ColorUtils = i9 + 1;
                    int i11 = bArr4[i9] & 255;
                    if (z12) {
                        z7 = z12;
                        jIsEnabledMessage = C.TIME_UNSET;
                    } else {
                        jIsEnabledMessage = TimeSignalCommand.IsEnabledMessage(parsableByteArray, j);
                        z7 = z12;
                    }
                    arrayList.add(new ComponentSplice(i11, jIsEnabledMessage, timestampAdjuster.FlutterError(jIsEnabledMessage), (byte) 0));
                    i8++;
                    i7 = i10;
                    z12 = z7;
                }
                z5 = z12;
                listEmptyList = arrayList;
            }
            if (z11) {
                byte[] bArr5 = parsableByteArray.IsEnabledMessage;
                int i12 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i12 + 1;
                long j4 = bArr5[i12] & 255;
                boolean z13 = (128 & j4) != 0;
                jICustomTabsCallbackDefault = ((((j4 & 1) << 32) | parsableByteArray.ICustomTabsCallbackDefault()) * 1000) / 90;
                z6 = z13;
            } else {
                z6 = false;
                jICustomTabsCallbackDefault = C.TIME_UNSET;
            }
            int i_CREATION = parsableByteArray._CREATION();
            byte[] bArr6 = parsableByteArray.IsEnabledMessage;
            int i13 = parsableByteArray.ColorUtils;
            List list2 = listEmptyList;
            parsableByteArray.ColorUtils = i13 + 1;
            int i14 = bArr6[i13] & 255;
            byte[] bArr7 = parsableByteArray.IsEnabledMessage;
            int i15 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i15 + 1;
            int i16 = bArr7[i15] & 255;
            list = list2;
            i3 = i16;
            i2 = i_CREATION;
            j3 = jICustomTabsCallbackDefault;
            z = z9;
            j2 = jIsEnabledMessage2;
            i = i14;
            z2 = z5;
            z3 = z6;
            z4 = z10;
        }
        return new SpliceInsertCommand(jICustomTabsCallbackDefault2, z8, z, z4, z2, j2, timestampAdjuster.FlutterError(j2), list, z3, j3, i2, i, i3);
    }

    public static final class ComponentSplice {
        public final int ColorUtils;
        public final long IsEnabledMessage;
        public final long IsEnabledMessageCompanion;

        /* synthetic */ ComponentSplice(int i, long j, long j2, byte b) {
            this(i, j, j2);
        }

        private ComponentSplice(int i, long j, long j2) {
            this.ColorUtils = i;
            this.IsEnabledMessageCompanion = j;
            this.IsEnabledMessage = j2;
        }

        public static ComponentSplice FlutterError(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public final String toString() {
        StringBuilder sb = new StringBuilder("SCTE-35 SpliceInsertCommand { programSplicePts=");
        sb.append(this.programSplicePts);
        sb.append(", programSplicePlaybackPositionUs= ");
        sb.append(this.programSplicePlaybackPositionUs);
        sb.append(" }");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.spliceEventId);
        parcel.writeByte(this.spliceEventCancelIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.outOfNetworkIndicator ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.programSpliceFlag ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.spliceImmediateFlag ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.programSplicePts);
        parcel.writeLong(this.programSplicePlaybackPositionUs);
        int size = this.componentSpliceList.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            ComponentSplice componentSplice = this.componentSpliceList.get(i2);
            parcel.writeInt(componentSplice.ColorUtils);
            parcel.writeLong(componentSplice.IsEnabledMessageCompanion);
            parcel.writeLong(componentSplice.IsEnabledMessage);
        }
        parcel.writeByte(this.autoReturn ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.breakDurationUs);
        parcel.writeInt(this.uniqueProgramId);
        parcel.writeInt(this.availNum);
        parcel.writeInt(this.availsExpected);
    }
}
