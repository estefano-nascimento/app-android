package io.grpc.okhttp.internal;

import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes5.dex */
final class DistinguishedNameParser {
    int ColorUtils;
    int ColorUtilsCompanion;
    final String FlutterError;
    char[] IsEnabledMessage;
    int IsEnabledMessageCompanion;
    int Messages_gKt;
    final int WakelockPlusApi;

    public DistinguishedNameParser(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.FlutterError = name;
        this.WakelockPlusApi = name.length();
    }

    final String ColorUtils() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        char c3;
        int i5;
        int i6;
        char c4;
        char c5;
        while (true) {
            i = this.Messages_gKt;
            i2 = this.WakelockPlusApi;
            if (i >= i2 || this.IsEnabledMessage[i] != ' ') {
                break;
            }
            this.Messages_gKt = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.ColorUtils = i;
        this.Messages_gKt = i + 1;
        while (true) {
            i3 = this.Messages_gKt;
            i4 = this.WakelockPlusApi;
            if (i3 >= i4 || (c5 = this.IsEnabledMessage[i3]) == '=' || c5 == ' ') {
                break;
            }
            this.Messages_gKt = i3 + 1;
        }
        if (i3 >= i4) {
            StringBuilder sb = new StringBuilder("Unexpected end of DN: ");
            sb.append(this.FlutterError);
            throw new IllegalStateException(sb.toString());
        }
        this.IsEnabledMessageCompanion = i3;
        if (this.IsEnabledMessage[i3] == ' ') {
            while (true) {
                i5 = this.Messages_gKt;
                i6 = this.WakelockPlusApi;
                if (i5 >= i6 || (c4 = this.IsEnabledMessage[i5]) == '=' || c4 != ' ') {
                    break;
                }
                this.Messages_gKt = i5 + 1;
            }
            if (this.IsEnabledMessage[i5] != '=' || i5 == i6) {
                StringBuilder sb2 = new StringBuilder("Unexpected end of DN: ");
                sb2.append(this.FlutterError);
                throw new IllegalStateException(sb2.toString());
            }
        }
        this.Messages_gKt++;
        while (true) {
            int i7 = this.Messages_gKt;
            if (i7 >= this.WakelockPlusApi || this.IsEnabledMessage[i7] != ' ') {
                break;
            }
            this.Messages_gKt = i7 + 1;
        }
        int i8 = this.IsEnabledMessageCompanion;
        int i9 = this.ColorUtils;
        if (i8 - i9 > 4) {
            char[] cArr = this.IsEnabledMessage;
            if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && (((c2 = cArr[i9 + 1]) == 'I' || c2 == 'i') && ((c3 = cArr[i9 + 2]) == 'D' || c3 == 'd')))) {
                this.ColorUtils = i9 + 4;
            }
        }
        char[] cArr2 = this.IsEnabledMessage;
        int i10 = this.ColorUtils;
        return new String(cArr2, i10, i8 - i10);
    }

    final char IsEnabledMessage() {
        int i;
        int i2 = this.Messages_gKt + 1;
        this.Messages_gKt = i2;
        if (i2 == this.WakelockPlusApi) {
            StringBuilder sb = new StringBuilder("Unexpected end of DN: ");
            sb.append(this.FlutterError);
            throw new IllegalStateException(sb.toString());
        }
        char c = this.IsEnabledMessage[i2];
        if (c == ' ' || c == '%' || c == '\\' || c == '_' || c == '\"' || c == '#') {
            return c;
        }
        switch (c) {
            case '*':
            case '+':
            case ',':
                return c;
            default:
                switch (c) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        return c;
                    default:
                        int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i2);
                        this.Messages_gKt++;
                        if (iIsEnabledMessageCompanion >= 128) {
                            if (iIsEnabledMessageCompanion >= 192 && iIsEnabledMessageCompanion <= 247) {
                                if (iIsEnabledMessageCompanion <= 223) {
                                    iIsEnabledMessageCompanion &= 31;
                                    i = 1;
                                } else if (iIsEnabledMessageCompanion <= 239) {
                                    iIsEnabledMessageCompanion &= 15;
                                    i = 2;
                                } else {
                                    iIsEnabledMessageCompanion &= 7;
                                    i = 3;
                                }
                                for (int i3 = 0; i3 < i; i3++) {
                                    int i4 = this.Messages_gKt;
                                    int i5 = i4 + 1;
                                    this.Messages_gKt = i5;
                                    if (i5 != this.WakelockPlusApi && this.IsEnabledMessage[i5] == '\\') {
                                        int i6 = i4 + 2;
                                        this.Messages_gKt = i6;
                                        int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(i6);
                                        this.Messages_gKt++;
                                        if ((iIsEnabledMessageCompanion2 & 192) == 128) {
                                            iIsEnabledMessageCompanion = (iIsEnabledMessageCompanion << 6) + (iIsEnabledMessageCompanion2 & 63);
                                        }
                                    }
                                }
                            }
                            return '?';
                        }
                        return (char) iIsEnabledMessageCompanion;
                }
        }
    }

    final int IsEnabledMessageCompanion(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 >= this.WakelockPlusApi) {
            StringBuilder sb = new StringBuilder("Malformed DN: ");
            sb.append(this.FlutterError);
            throw new IllegalStateException(sb.toString());
        }
        char[] cArr = this.IsEnabledMessage;
        char c = cArr[i];
        if (c >= '0' && c <= '9') {
            i2 = c - '0';
        } else if (c >= 'a' && c <= 'f') {
            i2 = c - 'W';
        } else {
            if (c < 'A' || c > 'F') {
                StringBuilder sb2 = new StringBuilder("Malformed DN: ");
                sb2.append(this.FlutterError);
                throw new IllegalStateException(sb2.toString());
            }
            i2 = c - '7';
        }
        char c2 = cArr[i4];
        if (c2 >= '0' && c2 <= '9') {
            i3 = c2 - '0';
        } else if (c2 >= 'a' && c2 <= 'f') {
            i3 = c2 - 'W';
        } else {
            if (c2 < 'A' || c2 > 'F') {
                StringBuilder sb3 = new StringBuilder("Malformed DN: ");
                sb3.append(this.FlutterError);
                throw new IllegalStateException(sb3.toString());
            }
            i3 = c2 - '7';
        }
        return (i2 << 4) + i3;
    }
}
