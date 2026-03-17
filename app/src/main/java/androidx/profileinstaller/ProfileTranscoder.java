package androidx.profileinstaller;

import com.dynatrace.android.agent.Global;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes6.dex */
class ProfileTranscoder {
    static final byte[] FlutterError = {112, 114, 111, 0};
    static final byte[] ColorUtils = {112, 114, 109, 0};

    private ProfileTranscoder() {
    }

    static byte[] FlutterError(InputStream inputStream, byte[] bArr) throws IOException {
        if (!Arrays.equals(bArr, Encoding.IsEnabledMessageCompanion(inputStream, bArr.length))) {
            throw Encoding.FlutterError("Invalid magic");
        }
        return Encoding.IsEnabledMessageCompanion(inputStream, ProfileVersion.WakelockPlusApi.length);
    }

    static void ColorUtils(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(FlutterError);
        outputStream.write(bArr);
    }

    static boolean FlutterError(OutputStream outputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        int length;
        if (!Arrays.equals(bArr, ProfileVersion.WakelockPlusApiCompanion)) {
            if (!Arrays.equals(bArr, ProfileVersion.WakelockPlusApi)) {
                if (!Arrays.equals(bArr, ProfileVersion.IsEnabledMessage)) {
                    if (!Arrays.equals(bArr, ProfileVersion.IsEnabledMessageCompanion)) {
                        if (!Arrays.equals(bArr, ProfileVersion.ColorUtils)) {
                            return false;
                        }
                        Encoding.IsEnabledMessageCompanion(outputStream, dexProfileDataArr.length);
                        for (DexProfileData dexProfileData : dexProfileDataArr) {
                            String strFlutterError = FlutterError(dexProfileData.FlutterError, dexProfileData.ColorUtils, ProfileVersion.ColorUtils);
                            Encoding.IsEnabledMessageCompanion(outputStream, Encoding.IsEnabledMessageCompanion(strFlutterError));
                            Encoding.IsEnabledMessageCompanion(outputStream, dexProfileData.ToggleMessage.size());
                            Encoding.IsEnabledMessageCompanion(outputStream, dexProfileData.ColorUtilsCompanion.length);
                            Encoding.ColorUtils(outputStream, dexProfileData.IsEnabledMessageCompanion);
                            Encoding.FlutterError(outputStream, strFlutterError);
                            Iterator<Integer> it = dexProfileData.ToggleMessage.keySet().iterator();
                            while (it.hasNext()) {
                                Encoding.IsEnabledMessageCompanion(outputStream, it.next().intValue());
                            }
                            for (int i : dexProfileData.ColorUtilsCompanion) {
                                Encoding.IsEnabledMessageCompanion(outputStream, i);
                            }
                        }
                        return true;
                    }
                    byte[] bArrColorUtilsCompanion = ColorUtilsCompanion(dexProfileDataArr, ProfileVersion.IsEnabledMessageCompanion);
                    Encoding.FlutterError(outputStream, dexProfileDataArr.length);
                    Encoding.ColorUtilsCompanion(outputStream, bArrColorUtilsCompanion);
                    return true;
                }
                Encoding.FlutterError(outputStream, dexProfileDataArr.length);
                for (DexProfileData dexProfileData2 : dexProfileDataArr) {
                    int size = dexProfileData2.ToggleMessage.size();
                    String strFlutterError2 = FlutterError(dexProfileData2.FlutterError, dexProfileData2.ColorUtils, ProfileVersion.IsEnabledMessage);
                    Encoding.IsEnabledMessageCompanion(outputStream, Encoding.IsEnabledMessageCompanion(strFlutterError2));
                    Encoding.IsEnabledMessageCompanion(outputStream, dexProfileData2.ColorUtilsCompanion.length);
                    Encoding.ColorUtils(outputStream, size * 4);
                    Encoding.ColorUtils(outputStream, dexProfileData2.IsEnabledMessageCompanion);
                    Encoding.FlutterError(outputStream, strFlutterError2);
                    Iterator<Integer> it2 = dexProfileData2.ToggleMessage.keySet().iterator();
                    while (it2.hasNext()) {
                        Encoding.IsEnabledMessageCompanion(outputStream, it2.next().intValue());
                        Encoding.IsEnabledMessageCompanion(outputStream, 0);
                    }
                    for (int i2 : dexProfileData2.ColorUtilsCompanion) {
                        Encoding.IsEnabledMessageCompanion(outputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArrColorUtilsCompanion2 = ColorUtilsCompanion(dexProfileDataArr, ProfileVersion.WakelockPlusApi);
            Encoding.FlutterError(outputStream, dexProfileDataArr.length);
            Encoding.ColorUtilsCompanion(outputStream, bArrColorUtilsCompanion2);
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(ColorUtils(dexProfileDataArr));
        arrayList.add(ColorUtilsCompanion(dexProfileDataArr));
        arrayList.add(IsEnabledMessage(dexProfileDataArr));
        long length2 = ((long) ProfileVersion.WakelockPlusApiCompanion.length) + ((long) FlutterError.length) + 4 + ((long) (arrayList.size() * 16));
        Encoding.ColorUtils(outputStream, arrayList.size());
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            WritableFileSection writableFileSection = (WritableFileSection) arrayList.get(i3);
            Encoding.ColorUtils(outputStream, writableFileSection.IsEnabledMessage.ToggleMessageCompanion);
            Encoding.ColorUtils(outputStream, length2);
            if (writableFileSection.ColorUtils) {
                long length3 = writableFileSection.FlutterError.length;
                byte[] bArrIsEnabledMessage = Encoding.IsEnabledMessage(writableFileSection.FlutterError);
                arrayList2.add(bArrIsEnabledMessage);
                Encoding.ColorUtils(outputStream, bArrIsEnabledMessage.length);
                Encoding.ColorUtils(outputStream, length3);
                length = bArrIsEnabledMessage.length;
            } else {
                arrayList2.add(writableFileSection.FlutterError);
                Encoding.ColorUtils(outputStream, writableFileSection.FlutterError.length);
                Encoding.ColorUtils(outputStream, 0L);
                length = writableFileSection.FlutterError.length;
            }
            length2 += (long) length;
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            outputStream.write((byte[]) arrayList2.get(i4));
        }
        return true;
    }

    private static WritableFileSection ColorUtils(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, dexProfileDataArr.length);
            int i = 2;
            for (DexProfileData dexProfileData : dexProfileDataArr) {
                Encoding.ColorUtils(byteArrayOutputStream, dexProfileData.IsEnabledMessageCompanion);
                Encoding.ColorUtils(byteArrayOutputStream, dexProfileData.WakelockPlusApi);
                Encoding.ColorUtils(byteArrayOutputStream, dexProfileData.ToggleMessageCompanion);
                String strFlutterError = FlutterError(dexProfileData.FlutterError, dexProfileData.ColorUtils, ProfileVersion.WakelockPlusApiCompanion);
                int iIsEnabledMessageCompanion = Encoding.IsEnabledMessageCompanion(strFlutterError);
                Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, iIsEnabledMessageCompanion);
                i = i + 14 + iIsEnabledMessageCompanion;
                Encoding.FlutterError(byteArrayOutputStream, strFlutterError);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i != byteArray.length) {
                StringBuilder sb = new StringBuilder();
                sb.append("Expected size ");
                sb.append(i);
                sb.append(", does not match actual size ");
                sb.append(byteArray.length);
                throw Encoding.FlutterError(sb.toString());
            }
            WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.DEX_FILES, i, byteArray, false);
            byteArrayOutputStream.close();
            return writableFileSection;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static WritableFileSection ColorUtilsCompanion(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dexProfileDataArr.length; i2++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i2];
                Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, i2);
                Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, dexProfileData.IsEnabledMessage);
                i = i + 4 + (dexProfileData.IsEnabledMessage * 2);
                FlutterError(byteArrayOutputStream, dexProfileData);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i != byteArray.length) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected size ");
            sb.append(i);
            sb.append(", does not match actual size ");
            sb.append(byteArray.length);
            throw Encoding.FlutterError(sb.toString());
        }
        WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.CLASSES, i, byteArray, true);
        byteArrayOutputStream.close();
        return writableFileSection;
    }

    private static WritableFileSection IsEnabledMessage(DexProfileData[] dexProfileDataArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        for (int i2 = 0; i2 < dexProfileDataArr.length; i2++) {
            try {
                DexProfileData dexProfileData = dexProfileDataArr[i2];
                Iterator<Map.Entry<Integer, Integer>> it = dexProfileData.ToggleMessage.entrySet().iterator();
                int iIntValue = 0;
                while (it.hasNext()) {
                    iIntValue |= it.next().getValue().intValue();
                }
                byte[] bArrIsEnabledMessage = IsEnabledMessage(dexProfileData);
                byte[] bArrColorUtils = ColorUtils(dexProfileData);
                Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, i2);
                int length = bArrIsEnabledMessage.length + 2 + bArrColorUtils.length;
                Encoding.ColorUtils(byteArrayOutputStream, length);
                Encoding.IsEnabledMessageCompanion(byteArrayOutputStream, iIntValue);
                byteArrayOutputStream.write(bArrIsEnabledMessage);
                byteArrayOutputStream.write(bArrColorUtils);
                i = i + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i != byteArray.length) {
            StringBuilder sb = new StringBuilder();
            sb.append("Expected size ");
            sb.append(i);
            sb.append(", does not match actual size ");
            sb.append(byteArray.length);
            throw Encoding.FlutterError(sb.toString());
        }
        WritableFileSection writableFileSection = new WritableFileSection(FileSectionType.METHODS, i, byteArray, true);
        byteArrayOutputStream.close();
        return writableFileSection;
    }

    private static byte[] IsEnabledMessage(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ColorUtils(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] ColorUtils(DexProfileData dexProfileData) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ColorUtilsCompanion(byteArrayOutputStream, dexProfileData);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] ColorUtilsCompanion(DexProfileData[] dexProfileDataArr, byte[] bArr) throws IOException {
        int i = 0;
        int iIsEnabledMessageCompanion = 0;
        for (DexProfileData dexProfileData : dexProfileDataArr) {
            iIsEnabledMessageCompanion += Encoding.IsEnabledMessageCompanion(FlutterError(dexProfileData.FlutterError, dexProfileData.ColorUtils, bArr)) + 16 + (dexProfileData.IsEnabledMessage * 2) + dexProfileData.WakelockPlusApiCompanion + ((((dexProfileData.ToggleMessageCompanion * 2) + 7) & (-8)) / 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iIsEnabledMessageCompanion);
        if (Arrays.equals(bArr, ProfileVersion.IsEnabledMessageCompanion)) {
            int length = dexProfileDataArr.length;
            while (i < length) {
                DexProfileData dexProfileData2 = dexProfileDataArr[i];
                ColorUtils(byteArrayOutputStream, dexProfileData2, FlutterError(dexProfileData2.FlutterError, dexProfileData2.ColorUtils, bArr));
                ColorUtilsCompanion(byteArrayOutputStream, dexProfileData2);
                FlutterError(byteArrayOutputStream, dexProfileData2);
                ColorUtils(byteArrayOutputStream, dexProfileData2);
                i++;
            }
        } else {
            for (DexProfileData dexProfileData3 : dexProfileDataArr) {
                ColorUtils(byteArrayOutputStream, dexProfileData3, FlutterError(dexProfileData3.FlutterError, dexProfileData3.ColorUtils, bArr));
            }
            int length2 = dexProfileDataArr.length;
            while (i < length2) {
                DexProfileData dexProfileData4 = dexProfileDataArr[i];
                ColorUtilsCompanion(byteArrayOutputStream, dexProfileData4);
                FlutterError(byteArrayOutputStream, dexProfileData4);
                ColorUtils(byteArrayOutputStream, dexProfileData4);
                i++;
            }
        }
        if (byteArrayOutputStream.size() != iIsEnabledMessageCompanion) {
            StringBuilder sb = new StringBuilder("The bytes saved do not match expectation. actual=");
            sb.append(byteArrayOutputStream.size());
            sb.append(" expected=");
            sb.append(iIsEnabledMessageCompanion);
            throw Encoding.FlutterError(sb.toString());
        }
        return byteArrayOutputStream.toByteArray();
    }

    private static void ColorUtils(byte[] bArr, int i, int i2, DexProfileData dexProfileData) {
        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i, i2, dexProfileData.ToggleMessageCompanion);
        int i3 = iIsEnabledMessageCompanion / 8;
        bArr[i3] = (byte) ((1 << (iIsEnabledMessageCompanion % 8)) | bArr[i3]);
    }

    private static void ColorUtils(OutputStream outputStream, DexProfileData dexProfileData, String str) throws IOException {
        Encoding.IsEnabledMessageCompanion(outputStream, Encoding.IsEnabledMessageCompanion(str));
        Encoding.IsEnabledMessageCompanion(outputStream, dexProfileData.IsEnabledMessage);
        Encoding.ColorUtils(outputStream, dexProfileData.WakelockPlusApiCompanion);
        Encoding.ColorUtils(outputStream, dexProfileData.IsEnabledMessageCompanion);
        Encoding.ColorUtils(outputStream, dexProfileData.ToggleMessageCompanion);
        Encoding.FlutterError(outputStream, str);
    }

    private static void ColorUtilsCompanion(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int i = 0;
        for (Map.Entry<Integer, Integer> entry : dexProfileData.ToggleMessage.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                Encoding.IsEnabledMessageCompanion(outputStream, iIntValue - i);
                Encoding.IsEnabledMessageCompanion(outputStream, 0);
                i = iIntValue;
            }
        }
    }

    private static void FlutterError(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        int iIntValue = 0;
        for (int i : dexProfileData.ColorUtilsCompanion) {
            Integer numValueOf = Integer.valueOf(i);
            Encoding.IsEnabledMessageCompanion(outputStream, numValueOf.intValue() - iIntValue);
            iIntValue = numValueOf.intValue();
        }
    }

    private static void ColorUtils(OutputStream outputStream, DexProfileData dexProfileData) throws IOException {
        byte[] bArr = new byte[(((dexProfileData.ToggleMessageCompanion * 2) + 7) & (-8)) / 8];
        for (Map.Entry<Integer, Integer> entry : dexProfileData.ToggleMessage.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                ColorUtils(bArr, 2, iIntValue, dexProfileData);
            }
            if ((iIntValue2 & 4) != 0) {
                ColorUtils(bArr, 4, iIntValue, dexProfileData);
            }
        }
        outputStream.write(bArr);
    }

    static DexProfileData[] ColorUtils(InputStream inputStream, byte[] bArr, String str) throws IOException {
        DexProfileData[] dexProfileDataArr;
        if (!Arrays.equals(bArr, ProfileVersion.WakelockPlusApi)) {
            throw Encoding.FlutterError("Unsupported version");
        }
        int iIsEnabledMessageCompanion = Encoding.IsEnabledMessageCompanion(inputStream);
        byte[] bArrColorUtils = Encoding.ColorUtils(inputStream, (int) Encoding.ColorUtilsCompanion(inputStream), (int) Encoding.ColorUtilsCompanion(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.FlutterError("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrColorUtils);
        try {
            if (byteArrayInputStream.available() == 0) {
                dexProfileDataArr = new DexProfileData[0];
            } else {
                DexProfileData[] dexProfileDataArr2 = new DexProfileData[iIsEnabledMessageCompanion];
                for (int i = 0; i < iIsEnabledMessageCompanion; i++) {
                    int iFlutterError = Encoding.FlutterError(byteArrayInputStream);
                    int iFlutterError2 = Encoding.FlutterError(byteArrayInputStream);
                    dexProfileDataArr2[i] = new DexProfileData(str, Encoding.IsEnabledMessage(byteArrayInputStream, iFlutterError), Encoding.ColorUtilsCompanion(byteArrayInputStream), iFlutterError2, (int) Encoding.ColorUtilsCompanion(byteArrayInputStream), (int) Encoding.ColorUtilsCompanion(byteArrayInputStream), new int[iFlutterError2], new TreeMap());
                }
                for (int i2 = 0; i2 < iIsEnabledMessageCompanion; i2++) {
                    DexProfileData dexProfileData = dexProfileDataArr2[i2];
                    int iAvailable = byteArrayInputStream.available() - dexProfileData.WakelockPlusApiCompanion;
                    int iFlutterError3 = 0;
                    while (byteArrayInputStream.available() > iAvailable) {
                        iFlutterError3 += Encoding.FlutterError(byteArrayInputStream);
                        dexProfileData.ToggleMessage.put(Integer.valueOf(iFlutterError3), 1);
                        for (int iFlutterError4 = Encoding.FlutterError(byteArrayInputStream); iFlutterError4 > 0; iFlutterError4--) {
                            Encoding.FlutterError(byteArrayInputStream);
                            int iIsEnabledMessageCompanion2 = Encoding.IsEnabledMessageCompanion(byteArrayInputStream);
                            if (iIsEnabledMessageCompanion2 != 6 && iIsEnabledMessageCompanion2 != 7) {
                                while (iIsEnabledMessageCompanion2 > 0) {
                                    Encoding.IsEnabledMessageCompanion(byteArrayInputStream);
                                    for (int iIsEnabledMessageCompanion3 = Encoding.IsEnabledMessageCompanion(byteArrayInputStream); iIsEnabledMessageCompanion3 > 0; iIsEnabledMessageCompanion3--) {
                                        Encoding.FlutterError(byteArrayInputStream);
                                    }
                                    iIsEnabledMessageCompanion2--;
                                }
                            }
                        }
                    }
                    if (byteArrayInputStream.available() == iAvailable) {
                        dexProfileData.ColorUtilsCompanion = ColorUtilsCompanion(byteArrayInputStream, dexProfileData.IsEnabledMessage);
                        BitSet bitSetValueOf = BitSet.valueOf(Encoding.IsEnabledMessageCompanion(byteArrayInputStream, Encoding.IsEnabledMessage(dexProfileData.ToggleMessageCompanion * 2)));
                        for (int i3 = 0; i3 < dexProfileData.ToggleMessageCompanion; i3++) {
                            int i4 = dexProfileData.ToggleMessageCompanion;
                            int i5 = !bitSetValueOf.get(IsEnabledMessageCompanion(2, i3, i4)) ? 0 : 2;
                            if (bitSetValueOf.get(IsEnabledMessageCompanion(4, i3, i4))) {
                                i5 |= 4;
                            }
                            if (i5 != 0) {
                                Integer num = dexProfileData.ToggleMessage.get(Integer.valueOf(i3));
                                if (num == null) {
                                    num = 0;
                                }
                                dexProfileData.ToggleMessage.put(Integer.valueOf(i3), Integer.valueOf(num.intValue() | i5));
                            }
                        }
                    } else {
                        throw Encoding.FlutterError("Read too much data during profile line parse");
                    }
                }
                dexProfileDataArr = dexProfileDataArr2;
            }
            byteArrayInputStream.close();
            return dexProfileDataArr;
        } finally {
        }
    }

    static DexProfileData[] ColorUtils(InputStream inputStream, byte[] bArr, byte[] bArr2, DexProfileData[] dexProfileDataArr) throws IOException {
        if (Arrays.equals(bArr, ProfileVersion.FlutterError)) {
            if (Arrays.equals(ProfileVersion.WakelockPlusApiCompanion, bArr2)) {
                throw Encoding.FlutterError("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return ColorUtilsCompanion(inputStream, bArr, dexProfileDataArr);
        }
        if (Arrays.equals(bArr, ProfileVersion.ColorUtilsCompanion)) {
            return IsEnabledMessage(inputStream, bArr2, dexProfileDataArr);
        }
        throw Encoding.FlutterError("Unsupported meta version");
    }

    private static DexProfileData[] ColorUtilsCompanion(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        if (!Arrays.equals(bArr, ProfileVersion.FlutterError)) {
            throw Encoding.FlutterError("Unsupported meta version");
        }
        int iIsEnabledMessageCompanion = Encoding.IsEnabledMessageCompanion(inputStream);
        byte[] bArrColorUtils = Encoding.ColorUtils(inputStream, (int) Encoding.ColorUtilsCompanion(inputStream), (int) Encoding.ColorUtilsCompanion(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.FlutterError("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrColorUtils);
        try {
            if (byteArrayInputStream.available() == 0) {
                dexProfileDataArr = new DexProfileData[0];
            } else {
                if (iIsEnabledMessageCompanion != dexProfileDataArr.length) {
                    throw Encoding.FlutterError("Mismatched number of dex files found in metadata");
                }
                String[] strArr = new String[iIsEnabledMessageCompanion];
                int[] iArr = new int[iIsEnabledMessageCompanion];
                for (int i = 0; i < iIsEnabledMessageCompanion; i++) {
                    int iFlutterError = Encoding.FlutterError(byteArrayInputStream);
                    iArr[i] = Encoding.FlutterError(byteArrayInputStream);
                    strArr[i] = Encoding.IsEnabledMessage(byteArrayInputStream, iFlutterError);
                }
                for (int i2 = 0; i2 < iIsEnabledMessageCompanion; i2++) {
                    DexProfileData dexProfileData = dexProfileDataArr[i2];
                    if (!dexProfileData.ColorUtils.equals(strArr[i2])) {
                        throw Encoding.FlutterError("Order of dexfiles in metadata did not match baseline");
                    }
                    dexProfileData.IsEnabledMessage = iArr[i2];
                    dexProfileData.ColorUtilsCompanion = ColorUtilsCompanion(byteArrayInputStream, dexProfileData.IsEnabledMessage);
                }
            }
            byteArrayInputStream.close();
            return dexProfileDataArr;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static DexProfileData[] IsEnabledMessage(InputStream inputStream, byte[] bArr, DexProfileData[] dexProfileDataArr) throws IOException {
        DexProfileData dexProfileData;
        int iFlutterError = Encoding.FlutterError(inputStream);
        byte[] bArrColorUtils = Encoding.ColorUtils(inputStream, (int) Encoding.ColorUtilsCompanion(inputStream), (int) Encoding.ColorUtilsCompanion(inputStream));
        if (inputStream.read() > 0) {
            throw Encoding.FlutterError("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrColorUtils);
        try {
            if (byteArrayInputStream.available() == 0) {
                dexProfileDataArr = new DexProfileData[0];
            } else {
                if (iFlutterError != dexProfileDataArr.length) {
                    throw Encoding.FlutterError("Mismatched number of dex files found in metadata");
                }
                for (int i = 0; i < iFlutterError; i++) {
                    Encoding.FlutterError(byteArrayInputStream);
                    String strIsEnabledMessage = Encoding.IsEnabledMessage(byteArrayInputStream, Encoding.FlutterError(byteArrayInputStream));
                    long jColorUtilsCompanion = Encoding.ColorUtilsCompanion(byteArrayInputStream);
                    int iFlutterError2 = Encoding.FlutterError(byteArrayInputStream);
                    if (dexProfileDataArr.length <= 0) {
                        dexProfileData = null;
                    } else {
                        int iIndexOf = strIsEnabledMessage.indexOf("!");
                        if (iIndexOf < 0) {
                            iIndexOf = strIsEnabledMessage.indexOf(Global.COLON);
                        }
                        String strSubstring = iIndexOf > 0 ? strIsEnabledMessage.substring(iIndexOf + 1) : strIsEnabledMessage;
                        for (int i2 = 0; i2 < dexProfileDataArr.length; i2++) {
                            if (dexProfileDataArr[i2].ColorUtils.equals(strSubstring)) {
                                dexProfileData = dexProfileDataArr[i2];
                                break;
                            }
                        }
                        dexProfileData = null;
                    }
                    if (dexProfileData == null) {
                        StringBuilder sb = new StringBuilder("Missing profile key: ");
                        sb.append(strIsEnabledMessage);
                        throw Encoding.FlutterError(sb.toString());
                    }
                    dexProfileData.WakelockPlusApi = jColorUtilsCompanion;
                    int[] iArrColorUtilsCompanion = ColorUtilsCompanion(byteArrayInputStream, iFlutterError2);
                    if (Arrays.equals(bArr, ProfileVersion.ColorUtils)) {
                        dexProfileData.IsEnabledMessage = iFlutterError2;
                        dexProfileData.ColorUtilsCompanion = iArrColorUtilsCompanion;
                    }
                }
            }
            byteArrayInputStream.close();
            return dexProfileDataArr;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static String FlutterError(String str, String str2, byte[] bArr) {
        String strFlutterError = ProfileVersion.FlutterError(bArr);
        if (str.length() <= 0) {
            return IsEnabledMessage(str2, strFlutterError);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(Global.COLON)) {
            return IsEnabledMessage(str2, strFlutterError);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(ProfileVersion.FlutterError(bArr));
        sb.append(str2);
        return sb.toString();
    }

    private static String IsEnabledMessage(String str, String str2) {
        if ("!".equals(str2)) {
            return str.replace(Global.COLON, "!");
        }
        return Global.COLON.equals(str2) ? str.replace("!", Global.COLON) : str;
    }

    private static int[] ColorUtilsCompanion(InputStream inputStream, int i) throws IOException {
        int[] iArr = new int[i];
        int iFlutterError = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iFlutterError += Encoding.FlutterError(inputStream);
            iArr[i2] = iFlutterError;
        }
        return iArr;
    }

    private static int IsEnabledMessageCompanion(int i, int i2, int i3) {
        if (i == 1) {
            throw Encoding.FlutterError("HOT methods are not stored in the bitmap");
        }
        if (i == 2) {
            return i2;
        }
        if (i == 4) {
            return i2 + i3;
        }
        StringBuilder sb = new StringBuilder("Unexpected flag: ");
        sb.append(i);
        throw Encoding.FlutterError(sb.toString());
    }
}
