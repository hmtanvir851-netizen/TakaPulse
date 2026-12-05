package com.example.ui.components;

import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import com.example.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FloatingCurvedBottomBar.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/example/ui/components/CurvedCradleShape;", "Landroidx/compose/ui/graphics/Shape;", "cradleRadius", "Landroidx/compose/ui/unit/Dp;", "cradleDepth", "cornerRadius", "<init>", "(FFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "createOutline", "Landroidx/compose/ui/graphics/Outline;", "size", "Landroidx/compose/ui/geometry/Size;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "density", "Landroidx/compose/ui/unit/Density;", "createOutline-Pq9zytI", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "app"}, k = BuildConfig.VERSION_CODE, mv = {2, 2, 0}, xi = 48)
/* loaded from: /tmp/apk_res/resources/classes8.dex */
public final class CurvedCradleShape implements Shape {
    public static final int $stable = 0;
    private final float cornerRadius;
    private final float cradleDepth;
    private final float cradleRadius;

    public /* synthetic */ CurvedCradleShape(float f, float f2, float f3, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3);
    }

    private CurvedCradleShape(float cradleRadius, float cradleDepth, float cornerRadius) {
        this.cradleRadius = cradleRadius;
        this.cradleDepth = cradleDepth;
        this.cornerRadius = cornerRadius;
    }

    public /* synthetic */ CurvedCradleShape(float f, float f2, float f3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Dp.constructor-impl(38) : f, (i & 2) != 0 ? Dp.constructor-impl(24) : f2, (i & 4) != 0 ? Dp.constructor-impl(32) : f3, null);
    }

    /* renamed from: createOutline-Pq9zytI, reason: not valid java name */
    public Outline m4createOutlinePq9zytI(long size, LayoutDirection layoutDirection, Density density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        float crRadiusPx = density.toPx-0680j_4(this.cradleRadius);
        float crDepthPx = density.toPx-0680j_4(this.cradleDepth);
        float cornerPx = density.toPx-0680j_4(this.cornerRadius);
        float width = Size.getWidth-impl(size);
        float height = Size.getHeight-impl(size);
        float centerX = width / 2.0f;
        Path Path = AndroidPath_androidKt.Path();
        Path.reset();
        Path.moveTo(cornerPx, 0.0f);
        float f = crRadiusPx * 1.55f;
        Path.lineTo(centerX - f, 0.0f);
        Path.cubicTo(centerX - (f * 0.55f), 0.0f, centerX - (f * 0.5f), crDepthPx, centerX, crDepthPx);
        Path.cubicTo(centerX + (0.5f * f), crDepthPx, centerX + (0.55f * f), 0.0f, centerX + f, 0.0f);
        Path.lineTo(width - cornerPx, 0.0f);
        Path.quadraticTo(width, 0.0f, width, cornerPx);
        Path.lineTo(width, height - cornerPx);
        Path.quadraticTo(width, height, width - cornerPx, height);
        Path.lineTo(cornerPx, height);
        Path.quadraticTo(0.0f, height, 0.0f, height - cornerPx);
        Path.lineTo(0.0f, cornerPx);
        Path.quadraticTo(0.0f, 0.0f, cornerPx, 0.0f);
        Path.close();
        return new Outline.Generic(Path);
    }
}
