package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.ParsableByteArray;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new Parcelable.Creator<SpliceScheduleCommand>() { // from class: androidx.media3.extractor.metadata.scte35.SpliceScheduleCommand.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ SpliceScheduleCommand[] newArray(int i) {
            return new SpliceScheduleCommand[i];
        }
    };
    public final List<Event> events;

    public static final class Event {
        public final int ColorUtils;
        public final int ColorUtilsCompanion;
        public final boolean FlutterError;
        public final List<ComponentSplice> IsEnabledMessage;
        public final long IsEnabledMessageCompanion;
        public final boolean Messages_gKt;
        public final boolean ToggleMessage;
        public final long ToggleMessageCompanion;
        public final int WakelockPlusApi;
        public final boolean WakelockPlusApiCompanion;
        public final long WakelockPlusApiCompanionExternalSyntheticLambda0;

        static /* synthetic */ void FlutterError(Event event, Parcel parcel) {
            parcel.writeLong(event.ToggleMessageCompanion);
            parcel.writeByte(event.ToggleMessage ? (byte) 1 : (byte) 0);
            parcel.writeByte(event.WakelockPlusApiCompanion ? (byte) 1 : (byte) 0);
            parcel.writeByte(event.Messages_gKt ? (byte) 1 : (byte) 0);
            int size = event.IsEnabledMessage.size();
            parcel.writeInt(size);
            for (int i = 0; i < size; i++) {
                ComponentSplice.IsEnabledMessageCompanion(event.IsEnabledMessage.get(i), parcel);
            }
            parcel.writeLong(event.WakelockPlusApiCompanionExternalSyntheticLambda0);
            parcel.writeByte(event.FlutterError ? (byte) 1 : (byte) 0);
            parcel.writeLong(event.IsEnabledMessageCompanion);
            parcel.writeInt(event.WakelockPlusApi);
            parcel.writeInt(event.ColorUtilsCompanion);
            parcel.writeInt(event.ColorUtils);
        }

        private Event(long j, boolean z, boolean z2, boolean z3, List<ComponentSplice> list, long j2, boolean z4, long j3, int i, int i2, int i3) {
            this.ToggleMessageCompanion = j;
            this.ToggleMessage = z;
            this.WakelockPlusApiCompanion = z2;
            this.Messages_gKt = z3;
            this.IsEnabledMessage = Collections.unmodifiableList(list);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j2;
            this.FlutterError = z4;
            this.IsEnabledMessageCompanion = j3;
            this.WakelockPlusApi = i;
            this.ColorUtilsCompanion = i2;
            this.ColorUtils = i3;
        }

        private Event(Parcel parcel) {
            this.ToggleMessageCompanion = parcel.readLong();
            this.ToggleMessage = parcel.readByte() == 1;
            this.WakelockPlusApiCompanion = parcel.readByte() == 1;
            this.Messages_gKt = parcel.readByte() == 1;
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(ComponentSplice.IsEnabledMessageCompanion(parcel));
            }
            this.IsEnabledMessage = Collections.unmodifiableList(arrayList);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = parcel.readLong();
            this.FlutterError = parcel.readByte() == 1;
            this.IsEnabledMessageCompanion = parcel.readLong();
            this.WakelockPlusApi = parcel.readInt();
            this.ColorUtilsCompanion = parcel.readInt();
            this.ColorUtils = parcel.readInt();
        }

        static /* synthetic */ Event FlutterError(Parcel parcel) {
            return new Event(parcel);
        }

        static /* synthetic */ Event FlutterError(ParsableByteArray parsableByteArray) {
            boolean z;
            boolean z2;
            int i;
            int i2;
            int i3;
            long j;
            long j2;
            long jICustomTabsCallbackDefault;
            long jICustomTabsCallbackDefault2 = parsableByteArray.ICustomTabsCallbackDefault();
            byte[] bArr = parsableByteArray.IsEnabledMessage;
            int i4 = parsableByteArray.ColorUtils;
            parsableByteArray.ColorUtils = i4 + 1;
            int i5 = bArr[i4] & 128;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = i5 != 0;
            ArrayList arrayList = new ArrayList();
            if (z5) {
                z = false;
                z2 = false;
                i = 0;
                i2 = 0;
                i3 = 0;
                j = C.TIME_UNSET;
                j2 = C.TIME_UNSET;
            } else {
                byte[] bArr2 = parsableByteArray.IsEnabledMessage;
                int i6 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i6 + 1;
                int i7 = bArr2[i6];
                boolean z6 = (i7 & 128) != 0;
                boolean z7 = (i7 & 64) != 0;
                boolean z8 = (i7 & 32) != 0;
                long jICustomTabsCallbackDefault3 = z7 ? parsableByteArray.ICustomTabsCallbackDefault() : C.TIME_UNSET;
                if (!z7) {
                    byte[] bArr3 = parsableByteArray.IsEnabledMessage;
                    int i8 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i8 + 1;
                    int i9 = bArr3[i8] & 255;
                    arrayList = new ArrayList(i9);
                    int i10 = 0;
                    while (i10 < i9) {
                        byte[] bArr4 = parsableByteArray.IsEnabledMessage;
                        int i11 = parsableByteArray.ColorUtils;
                        parsableByteArray.ColorUtils = i11 + 1;
                        arrayList.add(new ComponentSplice(bArr4[i11] & 255, parsableByteArray.ICustomTabsCallbackDefault(), z3 ? (byte) 1 : (byte) 0));
                        i10++;
                        z6 = z6;
                        z7 = z7;
                        i9 = i9;
                    }
                }
                boolean z9 = z6;
                boolean z10 = z7;
                if (z8) {
                    byte[] bArr5 = parsableByteArray.IsEnabledMessage;
                    int i12 = parsableByteArray.ColorUtils;
                    parsableByteArray.ColorUtils = i12 + 1;
                    long j3 = bArr5[i12] & 255;
                    z4 = (j3 & 128) != 0;
                    jICustomTabsCallbackDefault = ((((j3 & 1) << 32) | parsableByteArray.ICustomTabsCallbackDefault()) * 1000) / 90;
                } else {
                    jICustomTabsCallbackDefault = C.TIME_UNSET;
                }
                int i_CREATION = parsableByteArray._CREATION();
                byte[] bArr6 = parsableByteArray.IsEnabledMessage;
                int i13 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i13 + 1;
                int i14 = bArr6[i13] & 255;
                byte[] bArr7 = parsableByteArray.IsEnabledMessage;
                int i15 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i15 + 1;
                int i16 = bArr7[i15] & 255;
                z2 = z4;
                z3 = z9;
                j2 = jICustomTabsCallbackDefault;
                long j4 = jICustomTabsCallbackDefault3;
                i3 = i16;
                i2 = i14;
                j = j4;
                i = i_CREATION;
                z = z10;
            }
            return new Event(jICustomTabsCallbackDefault2, z5, z3, z, arrayList, j, z2, j2, i, i2, i3);
        }
    }

    public static final class ComponentSplice {
        public final int ColorUtilsCompanion;
        public final long FlutterError;

        /* synthetic */ ComponentSplice(int i, long j, byte b) {
            this(i, j);
        }

        static /* synthetic */ void IsEnabledMessageCompanion(ComponentSplice componentSplice, Parcel parcel) {
            parcel.writeInt(componentSplice.ColorUtilsCompanion);
            parcel.writeLong(componentSplice.FlutterError);
        }

        private ComponentSplice(int i, long j) {
            this.ColorUtilsCompanion = i;
            this.FlutterError = j;
        }

        static /* synthetic */ ComponentSplice IsEnabledMessageCompanion(Parcel parcel) {
            return new ComponentSplice(parcel.readInt(), parcel.readLong());
        }
    }

    private SpliceScheduleCommand(List<Event> list) {
        this.events = Collections.unmodifiableList(list);
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int i = parcel.readInt();
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(Event.FlutterError(parcel));
        }
        this.events = Collections.unmodifiableList(arrayList);
    }

    static SpliceScheduleCommand FlutterError(ParsableByteArray parsableByteArray) {
        byte[] bArr = parsableByteArray.IsEnabledMessage;
        int i = parsableByteArray.ColorUtils;
        parsableByteArray.ColorUtils = i + 1;
        int i2 = bArr[i] & 255;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Event.FlutterError(parsableByteArray));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int size = this.events.size();
        parcel.writeInt(size);
        for (int i2 = 0; i2 < size; i2++) {
            Event.FlutterError(this.events.get(i2), parcel);
        }
    }
}
