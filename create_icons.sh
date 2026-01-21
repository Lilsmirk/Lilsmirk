#!/bin/bash

# Create simple green PNG icons for different densities
# Using ImageMagick if available, otherwise touch empty files

if command -v convert &> /dev/null; then
    convert -size 48x48 xc:"#4CAF50" app/src/main/res/mipmap-mdpi/ic_launcher.png
    convert -size 72x72 xc:"#4CAF50" app/src/main/res/mipmap-hdpi/ic_launcher.png
    convert -size 96x96 xc:"#4CAF50" app/src/main/res/mipmap-xhdpi/ic_launcher.png
    convert -size 144x144 xc:"#4CAF50" app/src/main/res/mipmap-xxhdpi/ic_launcher.png
    convert -size 192x192 xc:"#4CAF50" app/src/main/res/mipmap-xxxhdpi/ic_launcher.png
    
    convert -size 48x48 xc:"#4CAF50" app/src/main/res/mipmap-mdpi/ic_launcher_round.png
    convert -size 72x72 xc:"#4CAF50" app/src/main/res/mipmap-hdpi/ic_launcher_round.png
    convert -size 96x96 xc:"#4CAF50" app/src/main/res/mipmap-xhdpi/ic_launcher_round.png
    convert -size 144x144 xc:"#4CAF50" app/src/main/res/mipmap-xxhdpi/ic_launcher_round.png
    convert -size 192x192 xc:"#4CAF50" app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png
else
    # Create placeholder files
    touch app/src/main/res/mipmap-mdpi/ic_launcher.png
    touch app/src/main/res/mipmap-hdpi/ic_launcher.png
    touch app/src/main/res/mipmap-xhdpi/ic_launcher.png
    touch app/src/main/res/mipmap-xxhdpi/ic_launcher.png
    touch app/src/main/res/mipmap-xxxhdpi/ic_launcher.png
    
    touch app/src/main/res/mipmap-mdpi/ic_launcher_round.png
    touch app/src/main/res/mipmap-hdpi/ic_launcher_round.png
    touch app/src/main/res/mipmap-xhdpi/ic_launcher_round.png
    touch app/src/main/res/mipmap-xxhdpi/ic_launcher_round.png
    touch app/src/main/res/mipmap-xxxhdpi/ic_launcher_round.png
fi
