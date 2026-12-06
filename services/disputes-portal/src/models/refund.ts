export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';

export interface Refund {
  id: string;
  updatedAt: string;
  note: string;
  attempts?: number;
  feeAmount: number;
  currency: string;
  productCode?: string;
  limitAmount: number;
  expiryDate: string;
  riskBand?: string;
  branchCode: string;
  dueDate: string;
  reference?: string;
  ratePercent: number;
  accountId: string;
  approvedBy?: string;
  createdAt: string;
  amount: number;
  channel?: string;
  customerId: string;
  reasonCode: string;
  priority?: number;
  region: string;
  effectiveDate: string;
  externalId?: string;
  score: number;
  status: string;
  active?: boolean;
  term: number;
}
