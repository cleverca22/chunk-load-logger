{ runCommand, openjdk8, gradle_7, zip, fetchFromGitHub, fetchurl }:

let
  crucible = fetchFromGitHub {
    owner = "CrucibleMC";
    repo = "Crucible";
    rev = "4165e2adfaf24ac43c96250f13a8542e0c61dc40";
    sha256 = "sha256-N1cQEnFdMMic9eHKMQyyx0OeW/FD6OC5J4QRlV+1Irs=";
  };
  crucibleLib = fetchurl {
    url = "https://github.com/CrucibleMC/Crucible/releases/download/staging-4165e2a/libraries.zip";
    sha256 = "sha256-RzrY+G1oi4u9XJ6p39XPho+Sz6eCr+ys5TO+qfhlQmw=";
  };
  crucible2 = fetchurl {
    url = "https://github.com/CrucibleMC/Crucible/releases/download/staging-4165e2a/Crucible-1.7.10-staging-4165e2a-dev-203-server.jar";
    sha256 = "sha256-zCUnXTf/FC5im0gF3ZOG1b4VgbdxvaHUboC/OtdMpgk=";
  };
in
runCommand "chunk-load-logger" {
  src = ./.;
  nativeBuildInputs = [ openjdk8 gradle_7 zip ];
} ''
  unpackPhase
  cd $sourceRoot
  pwd
  ls -lh
  ls -lh src/main/resources/mcmod.info
  mkdir output $out temp
  cp -v src/main/resources/mcmod.info output/

  mkdir -pv output/ca/earthtools/chunklog

  echo ${crucible2}

  ls -ltrh temp

  javac -verbose -cp '${crucible2}:${./minecraft_server.1.7.10.jar}' -sourcepath '${crucible}/forge/fml/src/main/java,src/main/java' src/main/java/ca/earthtools/chunklog/{ChunkHandler,ChunkLog}.java -d output

  cd output
  zip test mcmod.info ca/earthtools/chunklog/{ChunkHandler,ChunkLog}.class
  mv test.zip $out/test.jar
''
