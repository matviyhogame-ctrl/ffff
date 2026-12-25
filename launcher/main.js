const { app, BrowserWindow, ipcMain, shell } = require('electron');
const path = require('node:path');
const fs = require('node:fs/promises');
function mcDir(){return path.join(app.getPath('appData'),'.minecraft');}
async function installMod(){const source=app.isPackaged?path.join(process.resourcesPath,'mod.jar'):path.join(__dirname,'resources','mod.jar');await fs.access(source);const mods=path.join(mcDir(),'mods');await fs.mkdir(mods,{recursive:true});const target=path.join(mods,'ny-pogody-visuals.jar');await fs.copyFile(source,target);return target;}
ipcMain.handle('install-mod',async()=>({path:await installMod()}));
ipcMain.handle('open-mods',async()=>{const dir=path.join(mcDir(),'mods');await fs.mkdir(dir,{recursive:true});return shell.openPath(dir);});
ipcMain.handle('launch-minecraft',async()=>{await shell.openExternal('minecraft://');return true;});
function createWindow(){const win=new BrowserWindow({width:900,height:640,minWidth:760,minHeight:560,autoHideMenuBar:true,backgroundColor:'#090a10',webPreferences:{preload:path.join(__dirname,'preload.js'),contextIsolation:true,nodeIntegration:false}});win.loadFile(path.join(__dirname,'index.html'));}
app.whenReady().then(createWindow);app.on('window-all-closed',()=>{if(process.platform!=='darwin')app.quit();});