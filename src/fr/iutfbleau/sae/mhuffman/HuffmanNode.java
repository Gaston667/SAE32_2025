public class HuffmanNode{
	private char value;
	private int frequence;

	private HuffmanNode left;
	private HuffmanNode right;



	public HuffmanNode(char v,int f){
		this.value = v;
		this.frequence = f;
		this.right = null;
		this.left = null;
	}


	public void setSonLeft(HuffmanNode lef){
		this.left = lef;
	}

	public void setSonRight(HuffmanNode rig){
		this.right = rig;
	}

	public boolean isLead(HuffmanNode f){
		// on est une feuille si on a pas de fils gauche et ni de fils droit !
		boolean b = true;

		if(this.left == null && this.right == null){
			b = true;
		}else{
			b = false;
		}

		return b;
	}

	// ajouter d'autres méthode tel que les getters par exemple !!!
}