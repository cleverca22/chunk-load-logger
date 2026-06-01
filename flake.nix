{
  outputs = { self, nixpkgs }:
  let
    pkgs = import nixpkgs { system = "x86_64-linux"; config.permittedInsecurePackages = [ "gradle-7.6.6" ]; };
  in
  {
    packages.x86_64-linux.default = pkgs.callPackage ./. {};
  };
}
