#include <daily_weather.cpp>
#include <gtest/gtest.h>

TEST(Skies, Clear){
    EXPECT_EQ(Skies(0), "Clear Skies");

}

TEST(Skies, Scattered_Boundary){
    EXPECT_EQ(Skies(25), "Scattered Clouds");

}

TEST(Skies, InvalidNegative){
    EXPECT_THROW(Skies(-10), "Invalid cloud_cover value\n");

}
