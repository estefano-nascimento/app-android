package com.tencent.turingcam;

import com.google.common.base.Ascii;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes10.dex */
public class wheT7 {
    public static final String[] j = {"px", "dp", "sp", DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "in", "mm"};
    public GOzix a;
    public Map<String, String> b = new HashMap();
    public byte[] c;
    public String[] d;
    public int[] e;
    public int f;
    public int g;
    public int h;
    public int i;

    public Document a(InputStream inputStream) throws IOException {
        String strB;
        String string;
        String strB2;
        byte[] bArr;
        GOzix gOzix = new GOzix();
        this.a = gOzix;
        byte[] bArr2 = new byte[inputStream.available()];
        this.c = bArr2;
        inputStream.read(bArr2);
        inputStream.close();
        while (true) {
            int i = this.i;
            if (i >= this.c.length) {
                return gOzix.b;
            }
            int iA = a(i);
            int i2 = -1;
            if (iA != -1) {
                if (iA == 524291) {
                    GOzix gOzix2 = this.a;
                    Document documentNewDocument = gOzix2.c.newDocument();
                    gOzix2.b = documentNewDocument;
                    gOzix2.a.push(documentNewDocument);
                    this.i += 8;
                } else if (iA == 524672) {
                    int iA2 = a(this.i + 4);
                    int i3 = (iA2 / 4) - 2;
                    this.h = i3;
                    this.e = new int[i3];
                    for (int i4 = 0; i4 < this.h; i4++) {
                        this.e[i4] = a(((i4 + 2) * 4) + this.i);
                    }
                    this.i += iA2;
                } else if (iA != 1835009) {
                    switch (iA) {
                        case 1048832:
                            a(true);
                            break;
                        case 1048833:
                            a(false);
                            break;
                        case 1048834:
                            int iA3 = a(this.i + 16);
                            int iA4 = a(this.i + 20);
                            int i5 = this.i;
                            byte[] bArr3 = this.c;
                            int i6 = (65280 & (bArr3[i5 + 29] << 8)) | (bArr3[i5 + 28] & 255);
                            String strB3 = b(iA4);
                            if (iA3 == -1) {
                                string = strB3;
                                strB = "";
                            } else {
                                strB = b(iA3);
                                if (this.b.containsKey(strB)) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(this.b.get(strB));
                                    sb.append(':');
                                    sb.append(strB3);
                                    string = sb.toString();
                                } else {
                                    string = strB3;
                                }
                            }
                            this.i += 36;
                            lpjAh[] lpjahArr = new lpjAh[i6];
                            int i7 = 0;
                            while (i7 < i6) {
                                int iA5 = a(this.i);
                                int iA6 = a(this.i + 4);
                                int iA7 = a(this.i + 8);
                                int iA8 = a(this.i + 12);
                                int iA9 = a(this.i + 16);
                                lpjAh lpjah = new lpjAh();
                                lpjah.a = b(iA6);
                                if (iA5 == i2) {
                                    lpjah.c = null;
                                    lpjah.b = null;
                                } else {
                                    String strB4 = b(iA5);
                                    if (this.b.containsKey(strB4)) {
                                        lpjah.c = strB4;
                                        lpjah.b = this.b.get(strB4);
                                    }
                                }
                                if (iA7 == i2) {
                                    switch (iA8) {
                                        case 16777224:
                                            strB2 = String.format("@id/0x%08X", Integer.valueOf(iA9));
                                            break;
                                        case 33554440:
                                            strB2 = String.format("?id/0x%08X", Integer.valueOf(iA9));
                                            break;
                                        case 50331656:
                                            strB2 = b(iA9);
                                            break;
                                        case 67108872:
                                            strB2 = Float.toString(Float.intBitsToFloat(iA9));
                                            break;
                                        case 83886088:
                                            StringBuilder sb2 = new StringBuilder();
                                            sb2.append(Integer.toString(iA9 >> 8));
                                            sb2.append(j[iA9 & 255]);
                                            strB2 = sb2.toString();
                                            break;
                                        case 100663304:
                                            strB2 = new DecimalFormat("#.##%").format(((double) iA9) / 2.147483647E9d);
                                            break;
                                        case 268435464:
                                        case 285212680:
                                            strB2 = Integer.toString(iA9);
                                            break;
                                        case 301989896:
                                            strB2 = Boolean.toString(iA9 != 0);
                                            break;
                                        case 469762056:
                                        case 486539272:
                                            strB2 = String.format("#%08X", Integer.valueOf(iA9));
                                            break;
                                        default:
                                            strB2 = String.format("%08X/0x%08X", Integer.valueOf(iA8), Integer.valueOf(iA9));
                                            break;
                                    }
                                    lpjah.d = strB2;
                                } else {
                                    lpjah.d = b(iA7);
                                }
                                lpjahArr[i7] = lpjah;
                                this.i += 20;
                                i7++;
                                i2 = -1;
                            }
                            GOzix gOzix3 = this.a;
                            Element elementCreateElement = (strB == null || "".equals(strB)) ? gOzix3.b.createElement(strB3) : gOzix3.b.createElementNS(strB, string);
                            for (int i8 = 0; i8 < i6; i8++) {
                                lpjAh lpjah2 = lpjahArr[i8];
                                String str = lpjah2.c;
                                if (str == null || "".equals(str)) {
                                    elementCreateElement.setAttribute(lpjah2.a, lpjah2.d);
                                } else {
                                    String str2 = lpjah2.c;
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(lpjah2.b);
                                    sb3.append(':');
                                    sb3.append(lpjah2.a);
                                    elementCreateElement.setAttributeNS(str2, sb3.toString(), lpjah2.d);
                                }
                            }
                            gOzix3.a.peek().appendChild(elementCreateElement);
                            gOzix3.a.push(elementCreateElement);
                            break;
                        case 1048835:
                            int iA10 = a(this.i + 16);
                            b(a(this.i + 20));
                            if (iA10 != -1) {
                                b(iA10);
                            }
                            this.a.a.pop();
                            this.i += 24;
                            break;
                        case 1048836:
                            String strB5 = b(a(this.i + 16));
                            GOzix gOzix4 = this.a;
                            gOzix4.a.peek().appendChild(gOzix4.b.createCDATASection(strB5));
                            this.i += 28;
                            break;
                        default:
                            this.i += 4;
                            break;
                    }
                } else {
                    int iA11 = a(this.i + 4);
                    this.f = a(this.i + 8);
                    this.g = a(this.i + 12);
                    int i9 = this.i;
                    int iA12 = a(i9 + 20);
                    int iA13 = a(this.i + 24);
                    this.d = new String[this.f];
                    for (int i10 = 0; i10 < this.f; i10++) {
                        int iA14 = a(((i10 + 7) * 4) + this.i) + iA12 + i9;
                        String[] strArr = this.d;
                        byte[] bArr4 = this.c;
                        int i11 = bArr4[iA14 + 1];
                        int i12 = bArr4[iA14];
                        if (i11 == i12) {
                            bArr = new byte[i12];
                            for (int i13 = 0; i13 < i12; i13++) {
                                bArr[i13] = this.c[iA14 + 2 + i13];
                            }
                        } else {
                            int i14 = (i12 & 255) | ((i11 << 8) & 65280);
                            bArr = new byte[i14];
                            for (int i15 = 0; i15 < i14; i15++) {
                                bArr[i15] = this.c[(i15 * 2) + iA14 + 2];
                            }
                        }
                        strArr[i10] = new String(bArr);
                    }
                    if (iA13 > 0) {
                        for (int i16 = 0; i16 < this.g; i16++) {
                        }
                    }
                    this.i += iA11;
                }
            }
        }
    }

    public final String b(int i) {
        if (i < 0 || i >= this.f) {
            return null;
        }
        return this.d[i];
    }

    public final void a(boolean z) {
        int iA = a(this.i + 16);
        String strB = b(a(this.i + 20));
        String strB2 = b(iA);
        if (z) {
            this.b.put(strB, strB2);
        } else {
            this.b.remove(strB);
        }
        this.i += 24;
    }

    public final int a(int i) {
        byte[] bArr = this.c;
        return (bArr[i] & 255) | ((bArr[i + 3] << Ascii.CAN) & (-16777216)) | ((bArr[i + 2] << 16) & 16711680) | ((bArr[i + 1] << 8) & 65280);
    }
}
