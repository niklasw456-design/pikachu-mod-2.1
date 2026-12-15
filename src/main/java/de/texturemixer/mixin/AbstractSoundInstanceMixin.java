package de.texturemixer.mixin;

import de.texturemixer.SoundVolumes;
import net.minecraft.client.resources.sounds.AbstractSoundInstance;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Rechnet die im Reiter "Sound" eingestellte Lautstärke auf jeden abgespielten Sound. */
@Mixin(AbstractSoundInstance.class)
public abstract class AbstractSoundInstanceMixin {
    @Shadow
    public abstract Identifier getLocation();

    @Inject(method = "getVolume", at = @At("RETURN"), cancellable = true, require = 0)
    private void texturemixer$volume(CallbackInfoReturnable<Float> cir) {
        Float f = SoundVolumes.factor(getLocation());
        if (f != null) cir.setReturnValue(cir.getReturnValue() * f);
    }
}
