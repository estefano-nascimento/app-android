package androidx.browser.trusted;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
final class TokenContents {
    List<byte[]> ColorUtils;
    private final byte[] ColorUtilsCompanion;
    String IsEnabledMessage;

    static TokenContents ColorUtils(String str, List<byte[]> list) throws IOException {
        return new TokenContents(IsEnabledMessage(str, list), str, list);
    }

    private TokenContents(byte[] bArr, String str, List<byte[]> list) {
        this.ColorUtilsCompanion = bArr;
        this.IsEnabledMessage = str;
        this.ColorUtils = new ArrayList(list.size());
        for (byte[] bArr2 : list) {
            this.ColorUtils.add(Arrays.copyOf(bArr2, bArr2.length));
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.ColorUtilsCompanion, ((TokenContents) obj).ColorUtilsCompanion);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.ColorUtilsCompanion);
    }

    private static byte[] IsEnabledMessage(String str, List<byte[]> list) throws IOException {
        Collections.sort(list, new Comparator() { // from class: androidx.browser.trusted.TokenContents$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return TokenContents.FlutterError((byte[]) obj, (byte[]) obj2);
            }
        });
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        dataOutputStream.writeUTF(str);
        dataOutputStream.writeInt(list.size());
        for (byte[] bArr : list) {
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
        dataOutputStream.flush();
        return byteArrayOutputStream.toByteArray();
    }

    final void IsEnabledMessageCompanion() throws IOException {
        if (this.IsEnabledMessage != null) {
            return;
        }
        DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(this.ColorUtilsCompanion));
        this.IsEnabledMessage = dataInputStream.readUTF();
        int i = dataInputStream.readInt();
        this.ColorUtils = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = dataInputStream.readInt();
            byte[] bArr = new byte[i3];
            if (dataInputStream.read(bArr) != i3) {
                throw new IllegalStateException("Could not read fingerprint");
            }
            this.ColorUtils.add(bArr);
        }
    }

    public static /* synthetic */ int FlutterError(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2) {
            if (bArr == null) {
                return -1;
            }
            if (bArr2 == null) {
                return 1;
            }
            for (int i = 0; i < Math.min(bArr.length, bArr2.length); i++) {
                byte b = bArr[i];
                byte b2 = bArr2[i];
                if (b != b2) {
                    return b - b2;
                }
            }
            if (bArr.length != bArr2.length) {
                return bArr.length - bArr2.length;
            }
        }
        return 0;
    }
}
