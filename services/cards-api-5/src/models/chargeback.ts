export type Status = 'OPEN' | 'PENDING' | 'APPROVED' | 'REJECTED' | 'CLOSED';
export type Region = 'NORTH' | 'SOUTH' | 'EAST' | 'WEST' | 'LONDON';
export type RiskBand = 'LOW' | 'MEDIUM' | 'HIGH';
export type Channel = 'APP' | 'WEB' | 'BRANCH' | 'PHONE';

export interface Chargeback {
  id: string;
  customerId: string;
  score: number;
  reasonCode?: string;
  status: string;
  active: boolean;
  attempts?: number;
  region: string;
  externalId: string;
  limitAmount?: number;
  note: string;
  createdAt: string;
  branchCode?: string;
  riskBand: string;
  feeAmount: number;
  dueDate?: string;
  currency: string;
  accountId: string;
  amount?: number;
  approvedBy: string;
  term: number;
  reference?: string;
  priority: number;
  ratePercent: number;
  effectiveDate?: string;
  expiryDate: string;
  updatedAt: string;
  channel?: string;
  productCode: string;
}
