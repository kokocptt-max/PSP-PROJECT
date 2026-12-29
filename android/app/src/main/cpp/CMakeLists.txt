cmake_minimum_required(VERSION 3.22.1)
project(psp_android LANGUAGES CXX)

add_library(psp_android SHARED native-lib.cpp)

find_library(android_log log)

target_link_libraries(psp_android PRIVATE ${android_log})
