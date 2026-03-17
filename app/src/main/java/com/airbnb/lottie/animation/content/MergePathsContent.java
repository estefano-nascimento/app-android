package com.airbnb.lottie.animation.content;

import android.graphics.Matrix;
import android.graphics.Path;
import com.airbnb.lottie.animation.keyframe.TransformKeyframeAnimation;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes4.dex */
public class MergePathsContent implements PathContent, GreedyContent {
    private final String ColorUtils;
    private final MergePaths ColorUtilsCompanion;
    private final Path FlutterError = new Path();
    private final Path ToggleMessageCompanion = new Path();
    private final Path IsEnabledMessageCompanion = new Path();
    private final List<PathContent> IsEnabledMessage = new ArrayList();

    public MergePathsContent(MergePaths mergePaths) {
        this.ColorUtils = mergePaths.getName();
        this.ColorUtilsCompanion = mergePaths;
    }

    @Override // com.airbnb.lottie.animation.content.GreedyContent
    public final void ColorUtilsCompanion(ListIterator<Content> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Content contentPrevious = listIterator.previous();
            if (contentPrevious instanceof PathContent) {
                this.IsEnabledMessage.add((PathContent) contentPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public void setContents(List<Content> list, List<Content> list2) {
        for (int i = 0; i < this.IsEnabledMessage.size(); i++) {
            this.IsEnabledMessage.get(i).setContents(list, list2);
        }
    }

    @Override // com.airbnb.lottie.animation.content.PathContent
    public final Path ColorUtils() {
        this.IsEnabledMessageCompanion.reset();
        if (this.ColorUtilsCompanion.isHidden()) {
            return this.IsEnabledMessageCompanion;
        }
        int i = AnonymousClass1.ColorUtilsCompanion[this.ColorUtilsCompanion.getMode().ordinal()];
        if (i == 1) {
            for (int i2 = 0; i2 < this.IsEnabledMessage.size(); i2++) {
                this.IsEnabledMessageCompanion.addPath(this.IsEnabledMessage.get(i2).ColorUtils());
            }
        } else if (i == 2) {
            ColorUtils(Path.Op.UNION);
        } else if (i == 3) {
            ColorUtils(Path.Op.REVERSE_DIFFERENCE);
        } else if (i == 4) {
            ColorUtils(Path.Op.INTERSECT);
        } else if (i == 5) {
            ColorUtils(Path.Op.XOR);
        }
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: com.airbnb.lottie.animation.content.MergePathsContent$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtilsCompanion;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            ColorUtilsCompanion = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtilsCompanion[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtilsCompanion[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                ColorUtilsCompanion[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void ColorUtils(Path.Op op) {
        Matrix matrixColorUtilsCompanion;
        Matrix matrixColorUtilsCompanion2;
        this.ToggleMessageCompanion.reset();
        this.FlutterError.reset();
        for (int size = this.IsEnabledMessage.size() - 1; size > 0; size--) {
            PathContent pathContent = this.IsEnabledMessage.get(size);
            if (pathContent instanceof ContentGroup) {
                ContentGroup contentGroup = (ContentGroup) pathContent;
                List<PathContent> listIsEnabledMessageCompanion = contentGroup.IsEnabledMessageCompanion();
                for (int size2 = listIsEnabledMessageCompanion.size() - 1; size2 >= 0; size2--) {
                    Path pathColorUtils = listIsEnabledMessageCompanion.get(size2).ColorUtils();
                    TransformKeyframeAnimation transformKeyframeAnimation = contentGroup.IsEnabledMessage;
                    if (transformKeyframeAnimation != null) {
                        matrixColorUtilsCompanion2 = transformKeyframeAnimation.ColorUtilsCompanion();
                    } else {
                        contentGroup.ColorUtilsCompanion.reset();
                        matrixColorUtilsCompanion2 = contentGroup.ColorUtilsCompanion;
                    }
                    pathColorUtils.transform(matrixColorUtilsCompanion2);
                    this.ToggleMessageCompanion.addPath(pathColorUtils);
                }
            } else {
                this.ToggleMessageCompanion.addPath(pathContent.ColorUtils());
            }
        }
        PathContent pathContent2 = this.IsEnabledMessage.get(0);
        if (pathContent2 instanceof ContentGroup) {
            ContentGroup contentGroup2 = (ContentGroup) pathContent2;
            List<PathContent> listIsEnabledMessageCompanion2 = contentGroup2.IsEnabledMessageCompanion();
            for (int i = 0; i < listIsEnabledMessageCompanion2.size(); i++) {
                Path pathColorUtils2 = listIsEnabledMessageCompanion2.get(i).ColorUtils();
                TransformKeyframeAnimation transformKeyframeAnimation2 = contentGroup2.IsEnabledMessage;
                if (transformKeyframeAnimation2 != null) {
                    matrixColorUtilsCompanion = transformKeyframeAnimation2.ColorUtilsCompanion();
                } else {
                    contentGroup2.ColorUtilsCompanion.reset();
                    matrixColorUtilsCompanion = contentGroup2.ColorUtilsCompanion;
                }
                pathColorUtils2.transform(matrixColorUtilsCompanion);
                this.FlutterError.addPath(pathColorUtils2);
            }
        } else {
            this.FlutterError.set(pathContent2.ColorUtils());
        }
        this.IsEnabledMessageCompanion.op(this.FlutterError, this.ToggleMessageCompanion, op);
    }

    @Override // com.airbnb.lottie.animation.content.Content
    public String getName() {
        return this.ColorUtils;
    }
}
