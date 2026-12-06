export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';

export interface CashDrawer {
  id: string;
  productCode: string;
  createdAt: string;
  attempts?: number;
  reasonCode: string;
  reference: string;
  effectiveDate?: string;
  region: string;
  active: boolean;
  feeAmount?: number;
  customerId: string;
  dueDate: string;
  channel?: string;
  externalId: string;
  limitAmount: number;
  priority?: number;
  expiryDate: string;
  note: string;
  ratePercent?: number;
  status: string;
  score: number;
  amount?: number;
  term: number;
  accountId: string;
  currency?: string;
  branchCode: string;
  updatedAt: string;
  riskBand?: string;
  approvedBy: string;
}
