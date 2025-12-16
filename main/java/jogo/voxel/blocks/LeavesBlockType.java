package jogo.voxel.blocks;

import com. jme3.asset.AssetManager;
import com. jme3.material.Material;
import com.jme3.math.ColorRGBA;
import com. jme3.texture.Texture;
import jogo.voxel.VoxelBlockType;

public class LeavesBlockType extends VoxelBlockType {
    public LeavesBlockType() {
        super("dirt");
    }

    @Override
    public Material getMaterial(AssetManager assetManager) {


        Texture tex = assetManager.loadTexture("Textures/leaves.jpg");
        Material m = new Material(assetManager, "Common/MatDefs/Light/Lighting.j3md");
        m.setTexture("DiffuseMap", tex);
        m.setBoolean("UseMaterialColors", true);
        m.setColor("Diffuse", ColorRGBA.White);
        m.setColor("Specular", ColorRGBA.White.mult(0.02f));
        m.setFloat("Shininess", 8f);
        return m;
    }
}



