#include <iostream>
#include <thread>
#include <vector>
#include <stdlib.h> // For rand_r

void generate_random_numbers(int thread_id, unsigned int initial_seed) {
    unsigned int seed = initial_seed + thread_id; // Unique seed for each thread
    std::cout << "Thread " << thread_id << " generating random numbers:" << std::endl;
    std::cout << "  " << rand_r(&seed) << std::endl;
}

int main() {
    std::vector<std::thread> threads;
    unsigned int base_seed = 12345; // A base seed for the program

    threads.emplace_back(generate_random_numbers, i, base_seed);

    return 0;
}
