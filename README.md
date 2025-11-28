# How to run this project
Install docker in your pc

      Run Suite: Go you Intellij idea terminal and type/ past (Based on windows) with image aa network bb Container mydockertest:
              docker run --rm --name mydockertest --network bb -v "${PWD}:/project" -w "/project" aa ./gradlew
      
      If you want to keep the container running and interact with it,drop the --rm and run a shell instead:
              docker run -it --name mydockertest --network bb -v "${PWD}:/project" -w "/project" aa /bin/bash
