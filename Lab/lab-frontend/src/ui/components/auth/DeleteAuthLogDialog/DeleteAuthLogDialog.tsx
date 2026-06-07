import { Button, Dialog, DialogActions, DialogContent, DialogContentText, DialogTitle } from '@mui/material';
import type {AuthLog} from "../../../../api/types/user.ts";

interface DeleteAuthLogDialogProps {
  log: AuthLog;
  open: boolean,
  onClose: () => void;
  onDelete: (id: number) => Promise<void>;
}

const DeleteAuthLogDialog = ({ log, open, onClose, onDelete }: DeleteAuthLogDialogProps) => {
  const handleSubmit = async () => {
    await onDelete(log.id);
    onClose();
  };

  return (
    <Dialog open={open} onClose={onClose}>
      <DialogTitle>Delete Book</DialogTitle>
      <DialogContent>
        <DialogContentText>
          Are you sure you want to delete <strong>{log.username}</strong>? This action cannot be undone.
        </DialogContentText>
        <DialogActions>
          <Button onClick={onClose}>Cancel</Button>
          <Button onClick={handleSubmit} color='error' variant='contained'>Delete</Button>
        </DialogActions>
      </DialogContent>
    </Dialog>
  );
};

export default DeleteAuthLogDialog;