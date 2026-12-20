from conan import ConanFile


class MyOwnAppConan(ConanFile):
    name = "my-own-app"
    version = "0.1.0"
    settings = "os", "compiler", "build_type", "arch"