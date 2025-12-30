package exercise.builder;

public class BuilderPatternExample {

	// required parameters
	private String model;
	private String made;
	private String registrationNumber;

	//optional params
	private boolean music;
	private boolean airbag;

	private BuilderPatternExample(BuilderPatternExampleBuilder builderPatternExampleBuilder) {
		this.model = builderPatternExampleBuilder.model;
		this.made = builderPatternExampleBuilder.made;
		this.registrationNumber = builderPatternExampleBuilder.registrationNumber;
		this.music = builderPatternExampleBuilder.music;
		this.airbag = builderPatternExampleBuilder.airbag;
	}
		
	public String getModel() {
		return model;
	}

	public String getMade() {
		return made;
	}

	public String getRegistrationNumber() {
		return registrationNumber;
	}

	public boolean isMusic() {
		return music;
	}

	public boolean isAirbag() {
		return airbag;
	}

	public static class BuilderPatternExampleBuilder {
		// required parameters
		private String model;
		private String made;
		private String registrationNumber;

		//optional params
		private boolean music;
		private boolean airbag;

		BuilderPatternExampleBuilder(String model, String made, String registrationNumber) {
			this.model = model;
			this.made = made;
			this.registrationNumber = registrationNumber;
		}
		
		BuilderPatternExampleBuilder setMusic(boolean music) {
			this.music = music;
			return this;
		}
		
		BuilderPatternExampleBuilder setAirbag(boolean airbag) {
			this.airbag = airbag;
			return this;
		}
		
		BuilderPatternExample build() {
			return new BuilderPatternExample(this);
		}
	}
}
