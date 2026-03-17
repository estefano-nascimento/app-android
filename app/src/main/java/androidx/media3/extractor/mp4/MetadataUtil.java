package androidx.media3.extractor.mp4;

import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.Id3Util;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes6.dex */
final class MetadataUtil {
    private MetadataUtil() {
    }

    public static void IsEnabledMessageCompanion(int i, Metadata metadata, Format.Builder builder, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i2 = 0; i2 < metadata.entries.length; i2++) {
                Metadata.Entry entry = metadata.entries[i2];
                if (entry instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) entry;
                    if (!mdtaMetadataEntry.key.equals("com.android.capture.fps") || i == 2) {
                        metadata2 = metadata2.IsEnabledMessageCompanion(mdtaMetadataEntry);
                    }
                }
            }
        }
        int length = metadataArr.length;
        for (int i3 = 0; i3 < 3; i3++) {
            Metadata metadata3 = metadataArr[i3];
            if (metadata3 != null) {
                metadata2 = metadata2.IsEnabledMessageCompanion(metadata3.entries);
            }
        }
        if (metadata2.entries.length > 0) {
            builder.ICustomTabsCallbackStub = metadata2;
        }
    }

    private static TextInformationFrame IsEnabledMessage(int i, String str, ParsableByteArray parsableByteArray) {
        int iFlutterError = parsableByteArray.FlutterError();
        if (parsableByteArray.FlutterError() == 1684108385) {
            parsableByteArray.IsEnabledMessageCompanion(8);
            return new TextInformationFrame(str, (String) null, ImmutableList.of(parsableByteArray.ColorUtils(iFlutterError - 16)));
        }
        StringBuilder sb = new StringBuilder("Failed to parse text attribute: ");
        sb.append(Atom.ColorUtils(i));
        Log.ColorUtils("MetadataUtil", sb.toString());
        return null;
    }

    private static Id3Frame IsEnabledMessageCompanion(int i, String str, ParsableByteArray parsableByteArray, boolean z, boolean z2) {
        int iColorUtils = ColorUtils(parsableByteArray);
        if (z2) {
            iColorUtils = Math.min(1, iColorUtils);
        }
        if (iColorUtils >= 0) {
            if (z) {
                return new TextInformationFrame(str, (String) null, ImmutableList.of(Integer.toString(iColorUtils)));
            }
            return new CommentFrame(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iColorUtils));
        }
        StringBuilder sb = new StringBuilder("Failed to parse uint8 attribute: ");
        sb.append(Atom.ColorUtils(i));
        Log.ColorUtils("MetadataUtil", sb.toString());
        return null;
    }

    private static int ColorUtils(ParsableByteArray parsableByteArray) {
        int iFlutterError = parsableByteArray.FlutterError();
        if (parsableByteArray.FlutterError() == 1684108385) {
            parsableByteArray.IsEnabledMessageCompanion(8);
            int i = iFlutterError - 16;
            if (i == 1) {
                byte[] bArr = parsableByteArray.IsEnabledMessage;
                int i2 = parsableByteArray.ColorUtils;
                parsableByteArray.ColorUtils = i2 + 1;
                return bArr[i2] & 255;
            }
            if (i == 2) {
                return parsableByteArray._CREATION();
            }
            if (i == 3) {
                return parsableByteArray.CoroutineDebuggingKt();
            }
            if (i == 4 && (parsableByteArray.IsEnabledMessage[parsableByteArray.ColorUtils] & 128) == 0) {
                return parsableByteArray._BOUNDARY();
            }
        }
        Log.ColorUtils("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static TextInformationFrame IsEnabledMessageCompanion(int i, String str, ParsableByteArray parsableByteArray) {
        int iFlutterError = parsableByteArray.FlutterError();
        if (parsableByteArray.FlutterError() == 1684108385 && iFlutterError >= 22) {
            parsableByteArray.IsEnabledMessageCompanion(10);
            int i_CREATION = parsableByteArray._CREATION();
            if (i_CREATION > 0) {
                StringBuilder sb = new StringBuilder("");
                sb.append(i_CREATION);
                String string = sb.toString();
                int i_CREATION2 = parsableByteArray._CREATION();
                if (i_CREATION2 > 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    sb2.append("/");
                    sb2.append(i_CREATION2);
                    string = sb2.toString();
                }
                return new TextInformationFrame(str, (String) null, ImmutableList.of(string));
            }
        }
        StringBuilder sb3 = new StringBuilder("Failed to parse index/count attribute: ");
        sb3.append(Atom.ColorUtils(i));
        Log.ColorUtils("MetadataUtil", sb3.toString());
        return null;
    }

    public static Metadata.Entry ColorUtilsCompanion(ParsableByteArray parsableByteArray) {
        int iFlutterError = parsableByteArray.FlutterError() + parsableByteArray.ColorUtils;
        int iFlutterError2 = parsableByteArray.FlutterError();
        int i = (iFlutterError2 >> 24) & 255;
        Metadata.Entry commentFrame = null;
        boolean z = false;
        try {
            if (i == 169 || i == 253) {
                int i2 = 16777215 & iFlutterError2;
                if (i2 == 6516084) {
                    int iFlutterError3 = parsableByteArray.FlutterError();
                    if (parsableByteArray.FlutterError() == 1684108385) {
                        parsableByteArray.IsEnabledMessageCompanion(8);
                        String strColorUtils = parsableByteArray.ColorUtils(iFlutterError3 - 16);
                        commentFrame = new CommentFrame(C.LANGUAGE_UNDETERMINED, strColorUtils, strColorUtils);
                    } else {
                        StringBuilder sb = new StringBuilder("Failed to parse comment attribute: ");
                        sb.append(Atom.ColorUtils(iFlutterError2));
                        Log.ColorUtils("MetadataUtil", sb.toString());
                    }
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return commentFrame;
                }
                if (i2 == 7233901 || i2 == 7631467) {
                    TextInformationFrame textInformationFrameIsEnabledMessage = IsEnabledMessage(iFlutterError2, "TIT2", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage;
                }
                if (i2 == 6516589 || i2 == 7828084) {
                    TextInformationFrame textInformationFrameIsEnabledMessage2 = IsEnabledMessage(iFlutterError2, "TCOM", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage2;
                }
                if (i2 == 6578553) {
                    TextInformationFrame textInformationFrameIsEnabledMessage3 = IsEnabledMessage(iFlutterError2, "TDRC", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage3;
                }
                if (i2 == 4280916) {
                    TextInformationFrame textInformationFrameIsEnabledMessage4 = IsEnabledMessage(iFlutterError2, "TPE1", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage4;
                }
                if (i2 == 7630703) {
                    TextInformationFrame textInformationFrameIsEnabledMessage5 = IsEnabledMessage(iFlutterError2, "TSSE", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage5;
                }
                if (i2 == 6384738) {
                    TextInformationFrame textInformationFrameIsEnabledMessage6 = IsEnabledMessage(iFlutterError2, "TALB", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage6;
                }
                if (i2 == 7108978) {
                    TextInformationFrame textInformationFrameIsEnabledMessage7 = IsEnabledMessage(iFlutterError2, "USLT", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage7;
                }
                if (i2 == 6776174) {
                    TextInformationFrame textInformationFrameIsEnabledMessage8 = IsEnabledMessage(iFlutterError2, "TCON", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage8;
                }
                if (i2 == 6779504) {
                    TextInformationFrame textInformationFrameIsEnabledMessage9 = IsEnabledMessage(iFlutterError2, "TIT1", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage9;
                }
            } else {
                if (iFlutterError2 == 1735291493) {
                    String strFlutterError = Id3Util.FlutterError(ColorUtils(parsableByteArray) - 1);
                    if (strFlutterError != null) {
                        commentFrame = new TextInformationFrame("TCON", (String) null, ImmutableList.of(strFlutterError));
                    } else {
                        Log.ColorUtils("MetadataUtil", "Failed to parse standard genre code");
                    }
                    return commentFrame;
                }
                if (iFlutterError2 == 1684632427) {
                    TextInformationFrame textInformationFrameIsEnabledMessageCompanion = IsEnabledMessageCompanion(iFlutterError2, "TPOS", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessageCompanion;
                }
                if (iFlutterError2 == 1953655662) {
                    TextInformationFrame textInformationFrameIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(iFlutterError2, "TRCK", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessageCompanion2;
                }
                if (iFlutterError2 == 1953329263) {
                    Id3Frame id3FrameIsEnabledMessageCompanion = IsEnabledMessageCompanion(iFlutterError2, "TBPM", parsableByteArray, true, false);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return id3FrameIsEnabledMessageCompanion;
                }
                if (iFlutterError2 == 1668311404) {
                    Id3Frame id3FrameIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(iFlutterError2, "TCMP", parsableByteArray, true, true);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return id3FrameIsEnabledMessageCompanion2;
                }
                int i3 = 4;
                if (iFlutterError2 == 1668249202) {
                    int iFlutterError4 = parsableByteArray.FlutterError();
                    if (parsableByteArray.FlutterError() == 1684108385) {
                        int iIsEnabledMessageCompanion = Atom.IsEnabledMessageCompanion(parsableByteArray.FlutterError());
                        String str = iIsEnabledMessageCompanion == 13 ? MimeTypes.IMAGE_JPEG : iIsEnabledMessageCompanion == 14 ? "image/png" : null;
                        if (str == null) {
                            StringBuilder sb2 = new StringBuilder("Unrecognized cover art flags: ");
                            sb2.append(iIsEnabledMessageCompanion);
                            Log.ColorUtils("MetadataUtil", sb2.toString());
                        } else {
                            parsableByteArray.IsEnabledMessageCompanion(4);
                            int i4 = iFlutterError4 - 16;
                            byte[] bArr = new byte[i4];
                            parsableByteArray.IsEnabledMessageCompanion(bArr, 0, i4);
                            commentFrame = new ApicFrame(str, null, 3, bArr);
                        }
                    } else {
                        Log.ColorUtils("MetadataUtil", "Failed to parse cover art attribute");
                    }
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return commentFrame;
                }
                if (iFlutterError2 == 1631670868) {
                    TextInformationFrame textInformationFrameIsEnabledMessage10 = IsEnabledMessage(iFlutterError2, "TPE2", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage10;
                }
                if (iFlutterError2 == 1936682605) {
                    TextInformationFrame textInformationFrameIsEnabledMessage11 = IsEnabledMessage(iFlutterError2, "TSOT", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage11;
                }
                if (iFlutterError2 == 1936679276) {
                    TextInformationFrame textInformationFrameIsEnabledMessage12 = IsEnabledMessage(iFlutterError2, "TSOA", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage12;
                }
                if (iFlutterError2 == 1936679282) {
                    TextInformationFrame textInformationFrameIsEnabledMessage13 = IsEnabledMessage(iFlutterError2, "TSOP", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage13;
                }
                if (iFlutterError2 == 1936679265) {
                    TextInformationFrame textInformationFrameIsEnabledMessage14 = IsEnabledMessage(iFlutterError2, "TSO2", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage14;
                }
                if (iFlutterError2 == 1936679791) {
                    TextInformationFrame textInformationFrameIsEnabledMessage15 = IsEnabledMessage(iFlutterError2, "TSOC", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage15;
                }
                if (iFlutterError2 == 1920233063) {
                    Id3Frame id3FrameIsEnabledMessageCompanion3 = IsEnabledMessageCompanion(iFlutterError2, "ITUNESADVISORY", parsableByteArray, false, false);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return id3FrameIsEnabledMessageCompanion3;
                }
                if (iFlutterError2 == 1885823344) {
                    Id3Frame id3FrameIsEnabledMessageCompanion4 = IsEnabledMessageCompanion(iFlutterError2, "ITUNESGAPLESS", parsableByteArray, false, true);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return id3FrameIsEnabledMessageCompanion4;
                }
                if (iFlutterError2 == 1936683886) {
                    TextInformationFrame textInformationFrameIsEnabledMessage16 = IsEnabledMessage(iFlutterError2, "TVSHOWSORT", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage16;
                }
                if (iFlutterError2 == 1953919848) {
                    TextInformationFrame textInformationFrameIsEnabledMessage17 = IsEnabledMessage(iFlutterError2, "TVSHOW", parsableByteArray);
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return textInformationFrameIsEnabledMessage17;
                }
                if (iFlutterError2 == 757935405) {
                    int i5 = -1;
                    int i6 = -1;
                    String strColorUtils2 = null;
                    String strColorUtils3 = null;
                    while (parsableByteArray.ColorUtils < iFlutterError) {
                        int i7 = parsableByteArray.ColorUtils;
                        int iFlutterError5 = parsableByteArray.FlutterError();
                        int iFlutterError6 = parsableByteArray.FlutterError();
                        parsableByteArray.IsEnabledMessageCompanion(i3);
                        if (iFlutterError6 == 1835360622) {
                            strColorUtils2 = parsableByteArray.ColorUtils(iFlutterError5 - 12);
                        } else if (iFlutterError6 == 1851878757) {
                            strColorUtils3 = parsableByteArray.ColorUtils(iFlutterError5 - 12);
                        } else {
                            if (iFlutterError6 == 1684108385) {
                                i5 = i7;
                                i6 = iFlutterError5;
                            }
                            parsableByteArray.IsEnabledMessageCompanion(iFlutterError5 - 12);
                        }
                        i3 = 4;
                    }
                    if (strColorUtils2 != null && strColorUtils3 != null && i5 != -1) {
                        Assertions.ColorUtilsCompanion(i5 >= 0 && i5 <= parsableByteArray.ColorUtilsCompanion);
                        parsableByteArray.ColorUtils = i5;
                        parsableByteArray.IsEnabledMessageCompanion(16);
                        commentFrame = new InternalFrame(strColorUtils2, strColorUtils3, parsableByteArray.ColorUtils(i6 - 16));
                    }
                    if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                        z = true;
                    }
                    Assertions.ColorUtilsCompanion(z);
                    parsableByteArray.ColorUtils = iFlutterError;
                    return commentFrame;
                }
            }
            StringBuilder sb3 = new StringBuilder("Skipped unknown metadata entry: ");
            sb3.append(Atom.ColorUtils(iFlutterError2));
            Log.IsEnabledMessage("MetadataUtil", sb3.toString());
            if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtils = iFlutterError;
            return null;
        } finally {
            if (iFlutterError >= 0 && iFlutterError <= parsableByteArray.ColorUtilsCompanion) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtils = iFlutterError;
        }
    }

    public static MdtaMetadataEntry FlutterError(ParsableByteArray parsableByteArray, int i, String str) {
        while (true) {
            int i2 = parsableByteArray.ColorUtils;
            if (i2 >= i) {
                return null;
            }
            int iFlutterError = parsableByteArray.FlutterError();
            boolean z = false;
            if (parsableByteArray.FlutterError() == 1684108385) {
                int iFlutterError2 = parsableByteArray.FlutterError();
                int iFlutterError3 = parsableByteArray.FlutterError();
                int i3 = iFlutterError - 16;
                byte[] bArr = new byte[i3];
                parsableByteArray.IsEnabledMessageCompanion(bArr, 0, i3);
                return new MdtaMetadataEntry(str, bArr, iFlutterError3, iFlutterError2);
            }
            int i4 = i2 + iFlutterError;
            if (i4 >= 0 && i4 <= parsableByteArray.ColorUtilsCompanion) {
                z = true;
            }
            Assertions.ColorUtilsCompanion(z);
            parsableByteArray.ColorUtils = i4;
        }
    }

    public static void FlutterError(int i, GaplessInfoHolder gaplessInfoHolder, Format.Builder builder) {
        if (i != 1 || gaplessInfoHolder.IsEnabledMessageCompanion == -1 || gaplessInfoHolder.IsEnabledMessage == -1) {
            return;
        }
        builder.ArtificialStackFrames = gaplessInfoHolder.IsEnabledMessageCompanion;
        builder.WakelockPlusApiCodec = gaplessInfoHolder.IsEnabledMessage;
    }
}
