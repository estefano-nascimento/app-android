package kotlin.io.path;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.facetec.sdk.af$$ExternalSyntheticApiModelOutline0;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a&\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a&\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0082\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0003*\u00020\u0007H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0014\u001a\u00020\u0003*\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a|\u0010#\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072Q\b\u0002\u0010\u001f\u001aK\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0016\u0012\u0017\u0012\u00150\u001bj\u0002`\u001c¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u00172\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 ¢\u0006\u0004\b#\u0010$\u001a¹\u0001\u0010#\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00072Q\b\u0002\u0010\u001f\u001aK\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0016\u0012\u0017\u0012\u00150\u001bj\u0002`\u001c¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u00172\u0006\u0010!\u001a\u00020 2C\b\u0002\u0010(\u001a=\u0012\u0004\u0012\u00020%\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0018\u0012\b\b\u0019\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020&0\u0017¢\u0006\u0002\b'¢\u0006\u0004\b#\u0010)\u001a\u0011\u0010*\u001a\u00020\u0003*\u00020\u0007¢\u0006\u0004\b*\u0010\u0013\u001a\u001d\u0010,\u001a\f\u0012\b\u0012\u00060\u001bj\u0002`\u001c0+*\u00020\u0007H\u0002¢\u0006\u0004\b,\u0010-\u001a)\u0010/\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00070.2\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b/\u00100\u001a3\u00101\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00070.2\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b1\u00102\u001a5\u00107\u001a\u00020 *\b\u0012\u0004\u0012\u00020\u00070.2\u0006\u00103\u001a\u00020\u00072\u0012\u00106\u001a\n\u0012\u0006\b\u0001\u0012\u00020504\"\u000205H\u0002¢\u0006\u0004\b7\u00108\u001a\u0013\u0010:\u001a\u000209*\u00020&H\u0002¢\u0006\u0004\b:\u0010;\u001a\u0013\u0010:\u001a\u000209*\u00020\u001eH\u0002¢\u0006\u0004\b:\u0010<"}, d2 = {"Lkotlin/io/path/ExceptionsCollector;", "collector", "Lkotlin/Function0;", "", "function", "collectIfThrows$PathsKt__PathRecursiveFunctionsKt", "(Lkotlin/io/path/ExceptionsCollector;Lkotlin/jvm/functions/Function0;)V", "Ljava/nio/file/Path;", "path", "insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "entry", "parent", "insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", CoreConstants.Wrapper.Type.REACT_NATIVE, "tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "checkFileName", "(Ljava/nio/file/Path;)V", "checkNotSameAs$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/Path;Ljava/nio/file/Path;)V", "target", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "source", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", Constants.EXCEPTION, "Lkotlin/io/path/OnErrorResult;", "onError", "", "followLinks", "overwrite", "copyToRecursively", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;ZZ)Ljava/nio/file/Path;", "Lkotlin/io/path/CopyActionContext;", "Lkotlin/io/path/CopyActionResult;", "Lkotlin/ExtensionFunctionType;", "copyAction", "(Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;ZLkotlin/jvm/functions/Function3;)Ljava/nio/file/Path;", "deleteRecursively", "", "deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/Path;)Ljava/util/List;", "Ljava/nio/file/SecureDirectoryStream;", "enterDirectory$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "handleEntry$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/io/path/ExceptionsCollector;)V", "entryName", "", "Ljava/nio/file/LinkOption;", "options", "isDirectory$PathsKt__PathRecursiveFunctionsKt", "(Ljava/nio/file/SecureDirectoryStream;Ljava/nio/file/Path;[Ljava/nio/file/LinkOption;)Z", "Ljava/nio/file/FileVisitResult;", "toFileVisitResult$PathsKt__PathRecursiveFunctionsKt", "(Lkotlin/io/path/CopyActionResult;)Ljava/nio/file/FileVisitResult;", "(Lkotlin/io/path/OnErrorResult;)Ljava/nio/file/FileVisitResult;"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/io/path/PathsKt")
class PathsKt__PathRecursiveFunctionsKt extends PathsKt__PathReadWriteKt {
    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, Function3 function3, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = new Function3() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    return invoke(af$$ExternalSyntheticApiModelOutline0.m743m(obj2), af$$ExternalSyntheticApiModelOutline0.m743m(obj3), (Exception) obj4);
                }

                public final Void invoke(Path path3, Path path4, Exception exc) throws Exception {
                    Intrinsics.checkNotNullParameter(path3, "");
                    Intrinsics.checkNotNullParameter(path4, "");
                    Intrinsics.checkNotNullParameter(exc, "");
                    throw exc;
                }
            };
        }
        return PathsKt.copyToRecursively(path, path2, (Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult>) function3, z, z2);
    }

    public static final Path copyToRecursively(Path path, Path path2, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(path2, "");
        Intrinsics.checkNotNullParameter(function3, "");
        if (z2) {
            return PathsKt.copyToRecursively(path, path2, function3, z, new Function3<CopyActionContext, Path, Path, CopyActionResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ CopyActionResult invoke(CopyActionContext copyActionContext, Path path3, Path path4) {
                    return invoke2(copyActionContext, af$$ExternalSyntheticApiModelOutline0.m743m((Object) path3), af$$ExternalSyntheticApiModelOutline0.m743m((Object) path4));
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final CopyActionResult invoke2(CopyActionContext copyActionContext, Path path3, Path path4) {
                    Intrinsics.checkNotNullParameter(copyActionContext, "");
                    Intrinsics.checkNotNullParameter(path3, "");
                    Intrinsics.checkNotNullParameter(path4, "");
                    LinkOption[] linkOptions = LinkFollowing.INSTANCE.toLinkOptions(z);
                    boolean zIsDirectory = Files.isDirectory(path4, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1));
                    LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
                    if (!Files.isDirectory(path3, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length)) || !zIsDirectory) {
                        if (zIsDirectory) {
                            PathsKt.deleteRecursively(path4);
                        }
                        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
                        spreadBuilder.addSpread(linkOptions);
                        spreadBuilder.add(StandardCopyOption.REPLACE_EXISTING);
                        CopyOption[] copyOptionArr = (CopyOption[]) spreadBuilder.toArray(new CopyOption[spreadBuilder.size()]);
                        Intrinsics.checkNotNullExpressionValue(Files.copy(path3, path4, (CopyOption[]) Arrays.copyOf(copyOptionArr, copyOptionArr.length)), "");
                    }
                    return CopyActionResult.CONTINUE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            });
        }
        return PathsKt.copyToRecursively$default(path, path2, function3, z, (Function3) null, 8, (Object) null);
    }

    public static /* synthetic */ Path copyToRecursively$default(Path path, Path path2, Function3 function3, final boolean z, Function3 function32, int i, Object obj) {
        if ((i & 2) != 0) {
            function3 = new Function3() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.3
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Object invoke(Object obj2, Object obj3, Object obj4) {
                    return invoke(af$$ExternalSyntheticApiModelOutline0.m743m(obj2), af$$ExternalSyntheticApiModelOutline0.m743m(obj3), (Exception) obj4);
                }

                public final Void invoke(Path path3, Path path4, Exception exc) throws Exception {
                    Intrinsics.checkNotNullParameter(path3, "");
                    Intrinsics.checkNotNullParameter(path4, "");
                    Intrinsics.checkNotNullParameter(exc, "");
                    throw exc;
                }
            };
        }
        if ((i & 8) != 0) {
            function32 = new Function3<CopyActionContext, Path, Path, CopyActionResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.4
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ CopyActionResult invoke(CopyActionContext copyActionContext, Path path3, Path path4) {
                    return invoke2(copyActionContext, af$$ExternalSyntheticApiModelOutline0.m743m((Object) path3), af$$ExternalSyntheticApiModelOutline0.m743m((Object) path4));
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final CopyActionResult invoke2(CopyActionContext copyActionContext, Path path3, Path path4) {
                    Intrinsics.checkNotNullParameter(copyActionContext, "");
                    Intrinsics.checkNotNullParameter(path3, "");
                    Intrinsics.checkNotNullParameter(path4, "");
                    return copyActionContext.copyToIgnoringExistingDirectory(path3, path4, z);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            };
        }
        return PathsKt.copyToRecursively(path, path2, (Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult>) function3, z, (Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult>) function32);
    }

    public static final Path copyToRecursively(final Path path, final Path path2, final Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, boolean z, final Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> function32) throws FileSystemException {
        Path parent;
        Intrinsics.checkNotNullParameter(path, "");
        Intrinsics.checkNotNullParameter(path2, "");
        Intrinsics.checkNotNullParameter(function3, "");
        Intrinsics.checkNotNullParameter(function32, "");
        LinkOption[] linkOptions = LinkFollowing.INSTANCE.toLinkOptions(z);
        LinkOption[] linkOptionArr = (LinkOption[]) Arrays.copyOf(linkOptions, linkOptions.length);
        if (!Files.exists(path, (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))) {
            NioPathKt$$ExternalSyntheticApiModelOutline0.m$3();
            throw NioPathKt$$ExternalSyntheticApiModelOutline0.m1551m(path.toString(), path2.toString(), "The source file doesn't exist.");
        }
        if (Files.exists(path, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && (z || !Files.isSymbolicLink(path))) {
            boolean z2 = Files.exists(path2, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) && !Files.isSymbolicLink(path2);
            if ((!z2 || !Files.isSameFile(path, path2)) && Intrinsics.areEqual(path.getFileSystem(), path2.getFileSystem()) && (!z2 ? !((parent = path2.getParent()) == null || !Files.exists(parent, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0)) || !parent.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0]))) : path2.toRealPath(new LinkOption[0]).startsWith(path.toRealPath(new LinkOption[0])))) {
                NioPathKt$$ExternalSyntheticApiModelOutline0.m1572m$1();
                throw NioPathKt$$ExternalSyntheticApiModelOutline0.m(path.toString(), path2.toString(), "Recursively copying a directory into its subdirectory is prohibited.");
            }
        }
        final Path pathNormalize = path2.normalize();
        final ArrayList arrayList = new ArrayList();
        PathsKt.visitFileTree$default(path, 0, z, new Function1<FileVisitorBuilder, Unit>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Unit invoke(FileVisitorBuilder fileVisitorBuilder) {
                invoke2(fileVisitorBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FileVisitorBuilder fileVisitorBuilder) {
                Intrinsics.checkNotNullParameter(fileVisitorBuilder, "");
                final ArrayList<Path> arrayList2 = arrayList;
                final Function3<CopyActionContext, Path, Path, CopyActionResult> function33 = function32;
                final Path path3 = path;
                final Path path4 = path2;
                final Path path5 = pathNormalize;
                final Function3<Path, Path, Exception, OnErrorResult> function34 = function3;
                fileVisitorBuilder.onPreVisitDirectory(new Function2<Path, BasicFileAttributes, FileVisitResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ FileVisitResult invoke(Path path6, BasicFileAttributes basicFileAttributes) {
                        return invoke2(af$$ExternalSyntheticApiModelOutline0.m743m((Object) path6), NioPathKt$$ExternalSyntheticApiModelOutline0.m1557m((Object) basicFileAttributes));
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final FileVisitResult invoke2(Path path6, BasicFileAttributes basicFileAttributes) {
                        Intrinsics.checkNotNullParameter(path6, "");
                        Intrinsics.checkNotNullParameter(basicFileAttributes, "");
                        FileVisitResult fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt = PathsKt__PathRecursiveFunctionsKt.copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(arrayList2, function33, path3, path4, path5, function34, path6, basicFileAttributes);
                        ArrayList<Path> arrayList3 = arrayList2;
                        if (fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt == FileVisitResult.CONTINUE) {
                            arrayList3.add(path6);
                        }
                        return fileVisitResultCopyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                });
                fileVisitorBuilder.onVisitFile(new AnonymousClass2(arrayList, function32, path, path2, pathNormalize, function3));
                fileVisitorBuilder.onVisitFileFailed(new AnonymousClass3(function3, path, path2, pathNormalize));
                final ArrayList<Path> arrayList3 = arrayList;
                final Function3<Path, Path, Exception, OnErrorResult> function35 = function3;
                final Path path6 = path;
                final Path path7 = path2;
                final Path path8 = pathNormalize;
                fileVisitorBuilder.onPostVisitDirectory(new Function2<Path, IOException, FileVisitResult>() { // from class: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.copyToRecursively.5.4
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ FileVisitResult invoke(Path path9, IOException iOException) {
                        return invoke2(af$$ExternalSyntheticApiModelOutline0.m743m((Object) path9), iOException);
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final FileVisitResult invoke2(Path path9, IOException iOException) {
                        Intrinsics.checkNotNullParameter(path9, "");
                        CollectionsKt.removeLast(arrayList3);
                        if (iOException != null) {
                            return PathsKt__PathRecursiveFunctionsKt.copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(function35, path6, path7, path8, path9, iOException);
                        }
                        return FileVisitResult.CONTINUE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                });
            }

            /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Path, BasicFileAttributes, FileVisitResult> {
                final /* synthetic */ Function3<CopyActionContext, Path, Path, CopyActionResult> $copyAction;
                final /* synthetic */ Path $normalizedTarget;
                final /* synthetic */ Function3<Path, Path, Exception, OnErrorResult> $onError;
                final /* synthetic */ ArrayList<Path> $stack;
                final /* synthetic */ Path $target;
                final /* synthetic */ Path $this_copyToRecursively;

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ FileVisitResult invoke(Path path, BasicFileAttributes basicFileAttributes) {
                    return invoke2(af$$ExternalSyntheticApiModelOutline0.m743m((Object) path), NioPathKt$$ExternalSyntheticApiModelOutline0.m1557m((Object) basicFileAttributes));
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final FileVisitResult invoke2(Path path, BasicFileAttributes basicFileAttributes) {
                    Intrinsics.checkNotNullParameter(path, "");
                    Intrinsics.checkNotNullParameter(basicFileAttributes, "");
                    return PathsKt__PathRecursiveFunctionsKt.copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(this.$stack, this.$copyAction, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, this.$onError, path, basicFileAttributes);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass2(ArrayList<Path> arrayList, Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> function3, Path path, Path path2, Path path3, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function32) {
                    super(2, Intrinsics.Kotlin.class, "copy", "copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/attribute/BasicFileAttributes;)Ljava/nio/file/FileVisitResult;", 0);
                    this.$stack = arrayList;
                    this.$copyAction = function3;
                    this.$this_copyToRecursively = path;
                    this.$target = path2;
                    this.$normalizedTarget = path3;
                    this.$onError = function32;
                }
            }

            /* JADX INFO: renamed from: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt$copyToRecursively$5$3, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function2<Path, Exception, FileVisitResult> {
                final /* synthetic */ Path $normalizedTarget;
                final /* synthetic */ Function3<Path, Path, Exception, OnErrorResult> $onError;
                final /* synthetic */ Path $target;
                final /* synthetic */ Path $this_copyToRecursively;

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ FileVisitResult invoke(Path path, Exception exc) {
                    return invoke2(af$$ExternalSyntheticApiModelOutline0.m743m((Object) path), exc);
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final FileVisitResult invoke2(Path path, Exception exc) {
                    Intrinsics.checkNotNullParameter(path, "");
                    Intrinsics.checkNotNullParameter(exc, "");
                    return PathsKt__PathRecursiveFunctionsKt.copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(this.$onError, this.$this_copyToRecursively, this.$target, this.$normalizedTarget, path, exc);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                AnonymousClass3(Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, Path path, Path path2, Path path3) {
                    super(2, Intrinsics.Kotlin.class, com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Lkotlin/jvm/functions/Function3;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/nio/file/Path;Ljava/lang/Exception;)Ljava/nio/file/FileVisitResult;", 0);
                    this.$onError = function3;
                    this.$this_copyToRecursively = path;
                    this.$target = path2;
                    this.$normalizedTarget = path3;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        }, 1, (Object) null);
        return path2;
    }

    private static final Path copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2, Path path3, Path path4) throws IllegalFileNameException {
        Path pathResolve = path2.resolve(PathsKt.relativeTo(path4, path).toString());
        if (!pathResolve.normalize().startsWith(path3)) {
            throw new IllegalFileNameException(path4, pathResolve, "Copying files to outside the specified target directory is prohibited. The directory being recursively copied might contain an entry with an illegal name.");
        }
        Intrinsics.checkNotNull(pathResolve);
        return pathResolve;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function3, Path path, Path path2, Path path3, Path path4, Exception exc) {
        return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(function3.invoke(path4, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(path, path2, path3, path4), exc));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileVisitResult copyToRecursively$copy$PathsKt__PathRecursiveFunctionsKt(ArrayList<Path> arrayList, Function3<? super CopyActionContext, ? super Path, ? super Path, ? extends CopyActionResult> function3, Path path, Path path2, Path path3, Function3<? super Path, ? super Path, ? super Exception, ? extends OnErrorResult> function32, Path path4, BasicFileAttributes basicFileAttributes) {
        try {
            if (!arrayList.isEmpty()) {
                PathsKt.checkFileName(path4);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path4, af$$ExternalSyntheticApiModelOutline0.m743m(CollectionsKt.last((List) arrayList)));
            }
            return toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(function3.invoke(DefaultCopyActionContext.INSTANCE, path4, copyToRecursively$destination$PathsKt__PathRecursiveFunctionsKt(path, path2, path3, path4)));
        } catch (Exception e) {
            return copyToRecursively$error$PathsKt__PathRecursiveFunctionsKt(function32, path, path2, path3, path4, e);
        }
    }

    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(CopyActionResult copyActionResult) {
        int i = WhenMappings.$EnumSwitchMapping$0[copyActionResult.ordinal()];
        if (i == 1) {
            return FileVisitResult.CONTINUE;
        }
        if (i == 2) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 3) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    private static final FileVisitResult toFileVisitResult$PathsKt__PathRecursiveFunctionsKt(OnErrorResult onErrorResult) {
        int i = WhenMappings.$EnumSwitchMapping$1[onErrorResult.ordinal()];
        if (i == 1) {
            return FileVisitResult.TERMINATE;
        }
        if (i == 2) {
            return FileVisitResult.SKIP_SUBTREE;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final void deleteRecursively(Path path) throws FileSystemException {
        Intrinsics.checkNotNullParameter(path, "");
        List<Exception> listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt = deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(path);
        if (!listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt.isEmpty()) {
            FileSystemException fileSystemExceptionM = NioPathKt$$ExternalSyntheticApiModelOutline0.m("Failed to delete one or more files. See suppressed exceptions for details.");
            Iterator<T> it = listDeleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt.iterator();
            while (it.hasNext()) {
                ExceptionsKt.addSuppressed(fileSystemExceptionM, (Exception) it.next());
            }
            throw fileSystemExceptionM;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List<java.lang.Exception> deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path r8) {
        /*
            kotlin.io.path.ExceptionsCollector r0 = new kotlin.io.path.ExceptionsCollector
            r1 = 0
            r2 = 1
            r3 = 0
            r0.<init>(r1, r2, r3)
            java.nio.file.Path r4 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m$3(r8)
            if (r4 == 0) goto L46
            java.nio.file.DirectoryStream r5 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m1542m(r4)     // Catch: java.lang.Throwable -> L13
            goto L14
        L13:
            r5 = r3
        L14:
            if (r5 == 0) goto L46
            java.io.Closeable r5 = (java.io.Closeable) r5
            java.nio.file.DirectoryStream r6 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m1541m(r5)     // Catch: java.lang.Throwable -> L3f
            boolean r7 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m$1(r6)     // Catch: java.lang.Throwable -> L3f
            if (r7 == 0) goto L36
            r0.setPath(r4)     // Catch: java.lang.Throwable -> L3f
            java.nio.file.SecureDirectoryStream r2 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m1553m(r6)     // Catch: java.lang.Throwable -> L3f
            java.nio.file.Path r4 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m$2(r8)     // Catch: java.lang.Throwable -> L3f
            java.lang.String r6 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r6)     // Catch: java.lang.Throwable -> L3f
            handleEntry$PathsKt__PathRecursiveFunctionsKt(r2, r4, r3, r0)     // Catch: java.lang.Throwable -> L3f
            goto L37
        L36:
            r1 = r2
        L37:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3f
            kotlin.io.CloseableKt.closeFinally(r5, r3)
            if (r1 == 0) goto L49
            goto L46
        L3f:
            r8 = move-exception
            throw r8     // Catch: java.lang.Throwable -> L41
        L41:
            r0 = move-exception
            kotlin.io.CloseableKt.closeFinally(r5, r8)
            throw r0
        L46:
            insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(r8, r3, r0)
        L49:
            java.util.List r8 = r0.getCollectedExceptions()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.deleteRecursivelyImpl$PathsKt__PathRecursiveFunctionsKt(java.nio.file.Path):java.util.List");
    }

    private static final void collectIfThrows$PathsKt__PathRecursiveFunctionsKt(ExceptionsCollector exceptionsCollector, Function0<Unit> function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            exceptionsCollector.collect(e);
        }
    }

    private static final <R> R tryIgnoreNoSuchFileException$PathsKt__PathRecursiveFunctionsKt(Function0<? extends R> function0) {
        try {
            return function0.invoke();
        } catch (NoSuchFileException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035 A[Catch: Exception -> 0x003b, NoSuchFileException -> 0x003f, TRY_LEAVE, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x0005, B:5:0x0012, B:7:0x0022, B:9:0x002f, B:10:0x0035), top: B:17:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x003b, TRY_LEAVE, TryCatch #0 {Exception -> 0x003b, blocks: (B:4:0x0005, B:5:0x0012, B:7:0x0022, B:9:0x002f, B:10:0x0035), top: B:17:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void handleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream<java.nio.file.Path> r2, java.nio.file.Path r3, java.nio.file.Path r4, kotlin.io.path.ExceptionsCollector r5) {
        /*
            r5.enterEntry(r3)
            if (r4 == 0) goto L12
            java.nio.file.Path r0 = r5.getPath()     // Catch: java.lang.Exception -> L3b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L3b
            kotlin.io.path.PathsKt.checkFileName(r0)     // Catch: java.lang.Exception -> L3b
            checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(r0, r4)     // Catch: java.lang.Exception -> L3b
        L12:
            r4 = 1
            java.nio.file.LinkOption[] r4 = new java.nio.file.LinkOption[r4]     // Catch: java.lang.Exception -> L3b
            java.nio.file.LinkOption r0 = io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m1550m()     // Catch: java.lang.Exception -> L3b
            r1 = 0
            r4[r1] = r0     // Catch: java.lang.Exception -> L3b
            boolean r4 = isDirectory$PathsKt__PathRecursiveFunctionsKt(r2, r3, r4)     // Catch: java.lang.Exception -> L3b
            if (r4 == 0) goto L35
            int r4 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L3b
            enterDirectory$PathsKt__PathRecursiveFunctionsKt(r2, r3, r5)     // Catch: java.lang.Exception -> L3b
            int r0 = r5.getTotalExceptions()     // Catch: java.lang.Exception -> L3b
            if (r4 != r0) goto L3f
            io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m(r2, r3)     // Catch: java.lang.Exception -> L3b java.nio.file.NoSuchFileException -> L3f
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L3b java.nio.file.NoSuchFileException -> L3f
            goto L3f
        L35:
            io.ktor.util.NioPathKt$$ExternalSyntheticApiModelOutline0.m$1(r2, r3)     // Catch: java.lang.Exception -> L3b java.nio.file.NoSuchFileException -> L3f
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L3b java.nio.file.NoSuchFileException -> L3f
            goto L3f
        L3b:
            r2 = move-exception
            r5.collect(r2)
        L3f:
            r5.exitEntry(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.io.path.PathsKt__PathRecursiveFunctionsKt.handleEntry$PathsKt__PathRecursiveFunctionsKt(java.nio.file.SecureDirectoryStream, java.nio.file.Path, java.nio.file.Path, kotlin.io.path.ExceptionsCollector):void");
    }

    private static final void enterDirectory$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream<Path> secureDirectoryStream, Path path, ExceptionsCollector exceptionsCollector) {
        SecureDirectoryStream secureDirectoryStreamNewDirectoryStream;
        try {
            try {
                secureDirectoryStreamNewDirectoryStream = secureDirectoryStream.newDirectoryStream(path, LinkOption.NOFOLLOW_LINKS);
            } catch (NoSuchFileException unused) {
                secureDirectoryStreamNewDirectoryStream = null;
            }
            if (secureDirectoryStreamNewDirectoryStream == null) {
                return;
            }
            SecureDirectoryStream secureDirectoryStream2 = secureDirectoryStreamNewDirectoryStream;
            try {
                SecureDirectoryStream secureDirectoryStreamM1553m = NioPathKt$$ExternalSyntheticApiModelOutline0.m1553m((Object) secureDirectoryStream2);
                Iterator it = secureDirectoryStreamM1553m.iterator();
                while (it.hasNext()) {
                    Path fileName = af$$ExternalSyntheticApiModelOutline0.m743m(it.next()).getFileName();
                    Intrinsics.checkNotNullExpressionValue(fileName, "");
                    handleEntry$PathsKt__PathRecursiveFunctionsKt(secureDirectoryStreamM1553m, fileName, exceptionsCollector.getPath(), exceptionsCollector);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(secureDirectoryStream2, null);
            } finally {
            }
        } catch (Exception e) {
            exceptionsCollector.collect(e);
        }
    }

    private static final boolean isDirectory$PathsKt__PathRecursiveFunctionsKt(SecureDirectoryStream<Path> secureDirectoryStream, Path path, LinkOption... linkOptionArr) {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(NioPathKt$$ExternalSyntheticApiModelOutline0.m1556m((Object) secureDirectoryStream.getFileAttributeView(path, NioPathKt$$ExternalSyntheticApiModelOutline0.m$1(), (LinkOption[]) Arrays.copyOf(linkOptionArr, linkOptionArr.length))).readAttributes().isDirectory());
        } catch (NoSuchFileException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    private static final void insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2, ExceptionsCollector exceptionsCollector) {
        if (path2 != null) {
            try {
                PathsKt.checkFileName(path);
                checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(path, path2);
            } catch (Exception e) {
                exceptionsCollector.collect(e);
                return;
            }
        }
        if (Files.isDirectory(path, (LinkOption[]) Arrays.copyOf(new LinkOption[]{LinkOption.NOFOLLOW_LINKS}, 1))) {
            int totalExceptions = exceptionsCollector.getTotalExceptions();
            insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(path, exceptionsCollector);
            if (totalExceptions == exceptionsCollector.getTotalExceptions()) {
                Files.deleteIfExists(path);
                return;
            }
            return;
        }
        Files.deleteIfExists(path);
    }

    private static final void insecureEnterDirectory$PathsKt__PathRecursiveFunctionsKt(Path path, ExceptionsCollector exceptionsCollector) {
        DirectoryStream directoryStreamNewDirectoryStream;
        try {
            try {
                directoryStreamNewDirectoryStream = Files.newDirectoryStream(path);
            } catch (NoSuchFileException unused) {
                directoryStreamNewDirectoryStream = null;
            }
            if (directoryStreamNewDirectoryStream == null) {
                return;
            }
            DirectoryStream directoryStream = directoryStreamNewDirectoryStream;
            try {
                Iterator it = NioPathKt$$ExternalSyntheticApiModelOutline0.m1541m((Object) directoryStream).iterator();
                while (it.hasNext()) {
                    Path pathM743m = af$$ExternalSyntheticApiModelOutline0.m743m(it.next());
                    Intrinsics.checkNotNull(pathM743m);
                    insecureHandleEntry$PathsKt__PathRecursiveFunctionsKt(pathM743m, path, exceptionsCollector);
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(directoryStream, null);
            } finally {
            }
        } catch (Exception e) {
            exceptionsCollector.collect(e);
        }
    }

    public static final void checkFileName(Path path) throws IllegalFileNameException {
        Intrinsics.checkNotNullParameter(path, "");
        String name = PathsKt.getName(path);
        int iHashCode = name.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !name.equals("./")) {
                                return;
                            }
                        } else if (!name.equals("..")) {
                            return;
                        }
                    } else if (!name.equals("..\\")) {
                        return;
                    }
                } else if (!name.equals("../")) {
                    return;
                }
            } else if (!name.equals(".\\")) {
                return;
            }
        } else if (!name.equals(".")) {
            return;
        }
        throw new IllegalFileNameException(path);
    }

    private static final void checkNotSameAs$PathsKt__PathRecursiveFunctionsKt(Path path, Path path2) throws FileSystemLoopException {
        if (Files.isSymbolicLink(path) || !Files.isSameFile(path, path2)) {
            return;
        }
        NioPathKt$$ExternalSyntheticApiModelOutline0.m1575m$2();
        throw NioPathKt$$ExternalSyntheticApiModelOutline0.m1545m(path.toString());
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.CONTINUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.TERMINATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.SKIP_SUBTREE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.TERMINATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.SKIP_SUBTREE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }
}
